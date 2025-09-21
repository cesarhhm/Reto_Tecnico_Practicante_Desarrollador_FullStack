import React, { useState, useEffect } from "react";
import './App.css'

function App() {
  const [buses, setBuses] = useState([]);
  const [loading, setLoading] = useState(true);
  const [busId, setBusId] = useState("");
  const [page, setPage] = useState(0);
  const [totalPages, setTotalPages] = useState(0);
  const size = 5;

  // Función para traer todos los buses
  const fetchAllBuses = (pageNumber = 0) => {
    setLoading(true);
    fetch(`http://localhost:8080/bus/page?page=${pageNumber}&size=${size}`)
      .then((response) => response.json())
      .then((data) => {
        setBuses(data.content);
        setPage(data.number);
        setTotalPages(data.totalPages);
        setLoading(false);
      })
      .catch((error) => {
        console.error("Error al obtener buses:", error);
        setLoading(false);
      });
  };

  // Función para buscar un bus por ID
  const buscarBus = () => {
    if (!busId) {
      fetchAllBuses();
      return;
    }

    setLoading(true);
    fetch(`http://localhost:8080/bus/${busId}`)
      .then((response) => {
        if (!response.ok) throw new Error("Bus no encontrado");
        return response.json();
      })
      .then((data) => {
        setBuses([data]);
        setLoading(false);
      })
      .catch((error) => {
        console.error(error);
        setBuses([]);
        setLoading(false);
      });
  };


  useEffect(() => {
    fetchAllBuses();
  }, []);

  if (loading) {
    return <h2>Cargando buses...</h2>;
  }

  return (
    <div style={{ padding: "20px" }}>
      <h1>Lista de Buses</h1>

      <div className="search-bar">
        <input
          type="number"
          placeholder="Ingrese ID de bus"
          value={busId}
          onChange={(e) => setBusId(e.target.value)}
          className="search-input"
        />
        <button onClick={buscarBus} className="search-button">
          Buscar
        </button>
      </div>

      <table border="1" cellPadding="10">
        <thead>
          <tr>
            <th>ID</th>
            <th>Número</th>
            <th>Placa</th>
            <th>Fecha Creación</th>
            <th>Características</th>
            <th>Marca</th>
            <th>Estado</th>
          </tr>
        </thead>
        <tbody>
          {buses.length > 0 ? (
            buses.map((bus) => (
              <tr key={bus.idBus}>
                <td>{bus.idBus}</td>
                <td>{bus.numeroBus}</td>
                <td>{bus.placaBus}</td>
                <td>{new Date(bus.fechaCreacionBus).toLocaleString()}</td>
                <td>{bus.caracteristicaBus}</td>
                <td>{bus.marca?.nombreMarca || "Sin marca"}</td>
                <td>{bus.estadoBus === 1 ? "Activo" : "Inactivo"}</td>
              </tr>
            ))
          ) : (
            <tr>
              <td colSpan="7">No se encontraron buses</td>
            </tr>
          )}
        </tbody>
      </table>

      {!busId && (
        <div className="pagination">
          <button
            disabled={page === 0}
            onClick={() => fetchAllBuses(page - 1)}
          >
            ◀ Anterior
          </button>
          <span>Página {page + 1} de {totalPages}</span>
          <button
            disabled={page + 1 === totalPages}
            onClick={() => fetchAllBuses(page + 1)}
          >
            Siguiente ▶
          </button>
        </div>
      )}
    </div>
  );
}

export default App;

