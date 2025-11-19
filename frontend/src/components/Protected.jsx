import axios from "axios";
import { useEffect, useRef, useState } from "react";

const Protected = ({ token }) => {
  const hasInitialized = useRef(false);
  const [data, setData] = useState(null);

  useEffect(() => {
    if (hasInitialized.current) return; // prevent double init
    hasInitialized.current = true;

    axios
      .get("http://localhost:8081/api/v1/demo", {
        // .get("http://localhost:8081/api/v1/demo/hello-admin", {
        headers: {
          authorization: `Bearer ${token}`,
        },
      })
      .then((res) => setData(res.data))
      .catch((err) => {
        console.log(err);
      });
  }, []);

  return <>{data ? <h3>{data}</h3> : "Access denied!"}</>;
};

export default Protected;
