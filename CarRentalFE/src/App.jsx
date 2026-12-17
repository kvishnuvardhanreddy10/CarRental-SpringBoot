import { BrowserRouter, Route, Routes } from 'react-router-dom';
import AdminRegister from './AdminComponent/AdminRegister'
import './App.css'
import 'bootstrap/dist/css/bootstrap.min.css';
import AdminLogin from './AdminComponent/AdminLogin';
import Home from './AdminComponent/Home';

function App() {

  return (
    <>
      <BrowserRouter>
      <Routes>
        <Route path='/' element={<AdminLogin></AdminLogin>} ></Route>
        <Route path='/register' element={<AdminRegister></AdminRegister>} ></Route>
        <Route path='/dashboard' element={<Home></Home>} ></Route>
      </Routes>
      </BrowserRouter>
    </>
  )
}

export default App
