Este es el repositorio de la pruba tecnica, no lo pude finalizar, así entrego lo que me dio tiempo de hacer

En la carpeta de docker está el yml para ejecutar la bd en mongo y kafka

Una vez ejecutados los contenedores podremos iniciar nuetsra applicacion spring

Podemos hacer las operaciones CRUD usando la siguiente direccion
http://localhost:8081/api/productos

El formato de JSON para POST y put es el siguiente  

{ 
"name": "Camisa", 
"size": "M", 
"price": 150,
"stock": 1
}
GET: obtiene el stock actual total
POST: en caso de ya existir ese registro solo añadirá la cantidad nueva
PUT: Reduce en 1 el stock de la 
DELETE: elimina el producto en general
