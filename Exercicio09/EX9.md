Enum Prioridade: 

  - Troquei as Strings soltas ("urgente", "padrao") pelo enum Prioridade { URGENTE, PADRAO, LEVE }.

  - Assim evita erro de digitacao e so deixa usar as opcoes que realmente existem.

 Record DespachoPedido:
 
  - Usei um record (public record DespachoPedido(String codigo, Prioridade prioridadeFinal)) para guardar o codigo e a prioridade juntos.

  - O record e bom porque e bem curto, nao deixa mudar os dados depois de criado e ja cria sozinho o construtor, getters, equals, hashCode e toString.