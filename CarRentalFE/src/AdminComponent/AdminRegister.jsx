import { useState } from "react";
import axios from "axios";
import { Link } from "react-router-dom";

function AdminRegister(){

  const[adminId, setAdminId] = useState("");
  const[role, setRole] = useState("");
  const[password, setPassword] = useState("");

  const registerHandling = async (event) => {
    event.preventDefault();
    const inputs = {
      adminId,
      role,
      password
    }
    try {
      const response = await axios.post("http://localhost:8080/admin/register", inputs);
      const result = await response.data;
      console.log(response);
      alert(result);
    } catch (error) {
      alert("backend is not connected");
    }    
  }

  return(
    <form onSubmit={registerHandling} className="container border rounded-3 border-primary mt-5 p-3" style={{width:"300px"}}>

            <p className="text-center h4">Admin Registration</p>
            <input className="form-control mt-2" type="text" placeholder="Enter your id" onChange={(e)=>setAdminId(e.target.value)} required></input>
            <input className="form-control mt-2" type="text" placeholder="Enter your role" onChange={(e)=>setRole(e.target.value)} required></input>
            <input className="form-control mt-2" type="text" placeholder="Enter your password" onChange={(e)=>setPassword(e.target.value)} required></input>
            <button className="btn btn-success mt-2 w-100" >Register</button>
            <p className="text-center mt-2 ">Do you have an account?<Link to="/" className="btn btn-warning">Sign in</Link></p>
        
    </form>
  )
}

export default AdminRegister;

