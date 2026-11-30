
Atributos privados:

  - Deixei todos os atributos da classe Pedido (codigo, peso, destino/endereco, dataCriacao, prioridade) como private para proteger os dados

Validacao no Setter:

  - No setPeso(double novoPeso), coloquei um if para barrar peso menor ou igual a zero. Se vier um valor invalido, ele nao muda o peso antigo e retorna false para avisar que falhou.

Construtores:

  - Fiz mais de um construtor usando this(...) para reaproveitar codigo, deixar valores padrao quando falta alguma coisa e ja salvar a data e hora na hora que cria (LocalDateTime.now()).