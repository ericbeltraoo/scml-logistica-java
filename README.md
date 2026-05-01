SCML - Sistema de Controle de Manutenção e Logística 🚛
O SCML é um sistema desenvolvido em Java para o gerenciamento inteligente de operações logísticas. O foco do projeto é automatizar a tomada de decisão para a saída de veículos, cruzando dados de carga, veículos e pessoal para garantir segurança operacional e viabilidade financeira.

🚀 Funcionalidades
Validação de Segurança: O sistema impede que veículos saiam com carga acima de sua capacidade máxima de peso.

Análise de Viabilidade Econômica: Calcula o custo operacional da viagem (manutenção e combustível) e verifica se ele ultrapassa 30% do valor da carga.

Cálculo de Consumo: Informa a quantidade exata de litros de combustível que serão necessários para o trajeto com base no consumo médio do veículo.

Gestão de Pessoal e Frota: Armazena dados de motoristas e permite a simulação com múltiplos veículos para a mesma rota.

🛠️ Tecnologias Utilizadas
Linguagem: Java (JDK 17 ou superior)

Conceitos Aplicados:

Programação Orientada a Objetos (POO)

Membros Estáticos (Static Members)

Encapsulamento Lógico e Separação de Pacotes (application, entities, util)

Manipulação de I/O com Scanner e tratamento de buffer

📂 Estrutura do Projeto
O projeto está dividido em quatro pilares principais para garantir a manutenção e escalabilidade do código:

application: Contém a classe Main, responsável pela interface com o usuário e fluxo das simulações.

entities: Classes que representam o mundo real:

Motorista: Dados cadastrais do condutor.

Veiculo: Atributos técnicos e cálculos de consumo de combustível.

Carga: Informações sobre peso e valor comercial.

util: Classe Taxas, que centraliza as regras de negócio e cálculos globais (impostos, custos por KM e validações de segurança).

📊 Regras de Negócio Implementadas
Imposto: Aplicação de taxa fixa de 12% sobre o valor da carga.

Manutenção: Custo de R$ 2,10 por quilômetro rodado.

Limite Financeiro: A viagem é negada se o custo operacional for superior a 30% do valor total da carga transportada.

💻 Como Executar
Clone o repositório:

Bash
git clone https://github.com/ericbeltraoo/scml-logistica-java.git
Abra o projeto em sua IDE de preferência (VS Code, IntelliJ ou Eclipse).

Execute a classe Main.java localizada no pacote application.

Desenvolvido por Eric Beltrão Valente - LinkedIn
