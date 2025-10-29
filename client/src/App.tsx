import { Route, Routes, Link } from 'react-router-dom'

function Home() {
  return <div className="p-4">Hello Reddit Clone 👋</div>
}

export default function App() {
  return (
    <div className="min-h-screen bg-gray-50">
      <header className="bg-white border-b">
        <div className="max-w-4xl mx-auto p-4 flex gap-4">
          <Link to="/" className="font-bold">Reddit Clone</Link>
        </div>
      </header>
      <main className="max-w-4xl mx-auto p-4">
        <Routes>
          <Route path="/" element={<Home/>} />
        </Routes>
      </main>
    </div>
  )
}