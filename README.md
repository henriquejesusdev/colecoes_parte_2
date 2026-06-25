# colecoes_parte_2

Projeto Java utilizando Collections.

## Funcionalidade

- Le nome e sexo pelo console no formato `Nome-Sexo`
- Separa pessoas por sexo utilizando `Map`
- Armazena nomes em listas
- Imprime grupos separados

## Como compilar

```powershell
javac -d out src\colecoes_parte_2\PessoasPorSexo.java
```

Se o `javac` ainda nao estiver no PATH desta sessao, use o caminho completo do JDK instalado:

```powershell
& 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe' -d out src\colecoes_parte_2\PessoasPorSexo.java
```

## Como executar

```powershell
java -cp out colecoes_parte_2.PessoasPorSexo
```

Ou, usando o caminho completo:

```powershell
& 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\java.exe' -cp out colecoes_parte_2.PessoasPorSexo
```

## Exemplo de entrada

```text
Henrique-M, Maria-F, Joao-M, Ana-F
```
