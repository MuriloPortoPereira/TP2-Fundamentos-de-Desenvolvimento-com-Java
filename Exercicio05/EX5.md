Por que fiz sobrecarga:

* Criei dois metodos com o mesmo nome codigoValido, um recebe uma String sozinha  e o outro recebe um array String[]. 

* Isso funciona no Java porque os parametros sao diferentes, entao o proprio Java sabe qual chamar na hora que compila, sem dar conflito. 

* O metodo que recebe o array so chama o metodo da String por dentro, para nao  repetir a mesma logica duas vezes.