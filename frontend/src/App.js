import React, {useState} from 'react';
import axios from 'axios';

function App(){
  const [file, setFile] = useState(null);
  const [result, setResult] = useState(null);

  const onFileChange = (e) => {
    setFile(e.target.files[0]);
  }

  const upload = async () => {
    if(!file) return alert('Choose a file');
    const form = new FormData();
    form.append('file', file);
    try {
      const res = await axios.post((process.env.REACT_APP_API_URL || 'http://localhost:8080') + '/api/scans/upload', form, {
        headers: { 'Content-Type': 'multipart/form-data' }
      });
      setResult(res.data);
    } catch(err){
      setResult({ error: err.response?.data || err.message });
    }
  }

  return (<div style={{padding:20}}>
    <h2>MediScan Upload (React)</h2>
    <input type="file" onChange={onFileChange} />
    <button onClick={upload}>Upload</button>
    <pre>{result ? JSON.stringify(result, null, 2) : 'No result yet'}</pre>
  </div>)
}

export default App;
