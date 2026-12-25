import { useState } from 'react'
import './App.css'
import UserGreeting from "./UserGreeting.jsx";


function App() {


  return (
    <>
        {/*<Student name="Nitesh Kumavat" age={30} isStudent={true}/>*/}
        <UserGreeting isLoggedIn={true} username="broCode"/>
    </>
  );
}

export default App
