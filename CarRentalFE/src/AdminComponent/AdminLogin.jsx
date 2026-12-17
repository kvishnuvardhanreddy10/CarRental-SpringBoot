import axios from "axios";
import { useState } from "react";
import { Form, Link, useNavigate } from "react-router-dom";

function AdminLogin(){
  
  const[adminId, setAdminId] = useState("");
  const[password, setPassword] = useState("");
  const navigate = useNavigate();

  const adminLogin = async(event) => {
    event.preventDefault();

    const details = {
      adminId,
      password
    }
    try {
      const response = await axios.post("http://localhost:8080/admin/login", details);
      const result = await response.data;
      if(result == "login successful"){
        alert(result);
        navigate("/dashboard");
      }else{
        alert(result);
        
      }
    } catch (error) {
      alert("backend is not connected");
    }
  }
  return(
    <form onSubmit={adminLogin}  className="container border border-primary mt-5 p-3" style={{width:"300px"}}>
      <p className="text-center h4">Admin Login</p>
            <label className=" mt-2">Admin Id</label>
            <input className="form-control mt-2" type="text" placeholder="Enter your adminId" onChange={(e)=>setAdminId(e.target.value)}></input>
            <label className="mt-2">Admin Password</label>
            <input className="form-control mt-2" type="text" placeholder="Enter your password" onChange={(e)=>setPassword(e.target.value)}></input>
            <button className="btn btn-success w-100 mt-2">Login</button>
            <p className="text-center mt-2">Do not have an Account?<Link to="/register" className="btn btn-warning">Sign up</Link></p>
    </form>
  )
}

export default AdminLogin;