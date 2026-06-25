import {  useNavigate, Outlet } from "react-router-dom";
import { getToken } from "../service/AuthService";
import { useEffect } from "react";


const ProtectedRoute = () => {
  useEffect(()=>{

  },[])
  const token = getToken()
  const navigate = useNavigate();
  // return <Outlet/> affiche les routes enfants 
  return token ? <Outlet /> : navigate("/login");
};

export default ProtectedRoute;