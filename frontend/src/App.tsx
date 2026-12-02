import { useEffect, useState } from 'react'

function App() {
  const [message, setMessage] = useState('...')

  useEffect(() => {
    fetch('/api/hello')
      .then((res) => res.json())
      .then((data: { message: string }) => setMessage(data.message))
      .catch(() => setMessage('API indisponible'))
  }, [])

  return (
    <main>
      <h1>Flobaet</h1>
      <p>{message}</p>
    </main>
  )
}

export default App
