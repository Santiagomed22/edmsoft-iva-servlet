const inputCosto = document.getElementById("costoProducto");
const errorCosto = document.getElementById("error-costo");
const formIva = document.getElementById("form-iva");

inputCosto.addEventListener("beforeinput", (event) => {
  if (event.data && /[^0-9.,]/.test(event.data)) {
    event.preventDefault();
    errorCosto.textContent = "No se permiten letras ni símbolos en el costo.";
  }
});

inputCosto.addEventListener("input", () => {
  const valorNormalizado = inputCosto.value.replace(",", ".");
  if (!inputCosto.value) {
    errorCosto.textContent = "";
    return;
  }
  if (/[a-zA-Z]/.test(inputCosto.value) || Number.isNaN(Number(valorNormalizado))) {
    errorCosto.textContent = "No se permiten letras en el campo del costo.";
  } else {
    errorCosto.textContent = "";
  }
});

formIva.addEventListener("submit", (event) => {
  const nombre = document.getElementById("nombreProducto").value.trim();
  const costoNum = Number(inputCosto.value.trim().replace(",", "."));

  if (!nombre) {
    event.preventDefault();
    alert("Ingresa el nombre del producto.");
    return;
  }

  if (!inputCosto.value.trim() || Number.isNaN(costoNum) || costoNum <= 0) {
    event.preventDefault();
    errorCosto.textContent = "Ingresa un costo numérico válido mayor a 0.";
    inputCosto.focus();
  }
});