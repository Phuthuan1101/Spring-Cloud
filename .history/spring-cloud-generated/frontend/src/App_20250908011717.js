import React, {useState} from 'react';
import axios from 'axios';

function App(){
  const [email, setEmail] = useState('viet@gmail.com');
  const [resp, setResp] = useState(null);

  const createUser = async () => {
    const r = await axios.post('http://localhost:8080/users', {email});
    setResp(r.data);
  }

  const createProduct = async () => {
    const r = await axios.post('http://localhost:8080/products', {ownerEmail: email, name: 'Sample'});
    setResp(r.data);
  }

  return (
    <div style={{padding:20}}>
      <h2>Simple Frontend</h2>
      <div>
        <label>Email: </label>
        <input value={email} onChange={e=>setEmail(e.target.value)} />
      </div>
      <button onClick={createUser}>Create User (calls gateway /users)</button>
      <button onClick={createProduct}>Create Product (calls gateway /products)</button>
      <pre>{JSON.stringify(resp, null, 2)}</pre>
    </div>
  )
}

export default App;
