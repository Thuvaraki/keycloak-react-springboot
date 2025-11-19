import { useEffect, useState, useRef } from "react";
// useRef → keeps a persistent value that doesn’t trigger re-renders.
import keycloak from "../keycloak/keycloak";

const useAuth = () => {
  const [isLogin, setLogin] = useState(false);
  const hasInitialized = useRef(false); // hasInitialized → a ref to prevent initializing Keycloak more than once.
  const [token, setToken] = useState(null);

  useEffect(() => {
    if (hasInitialized.current) return; // Checks if Keycloak has already been initialized.
    hasInitialized.current = true; // Marks that initialization is happening/done.

    keycloak
      .init({ onLoad: "login-required" }) // forces the user to login immediately if not already authenticated.
      .then((authenticated) => {
        setLogin(authenticated);
        setToken(keycloak.token);
      })
      .catch((err) => {
        console.error("Keycloak init error:", err);
        setLogin(false);
      });
  }, []);

  return [isLogin, token];
};

export default useAuth;
