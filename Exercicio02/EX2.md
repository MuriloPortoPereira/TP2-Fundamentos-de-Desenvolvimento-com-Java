Validacao sem Regex: 

- O codigo precisa ter 3 letras maiusculas e 4 numeros. 

- Para checar isso fiz assim:  

- Verifico se o tamanho e igual a 7 (length() == 7). 

- Uso Character.isLetter() e checo se ta entre 'A' e 'Z' para aceitar so letra maiuscula normal. 

- Uso Character.isDigit() nas posicoes 3 ate 6 para garantir que sao numeros.