# Evaluation d'impact environnemental - exo RDV3
# Fiche pour les recruteurs/recruteuses

Cet exercice technique est prévu pour des profils back-end java au niveau Z-advanced.
Il a pour objectif de pouvoir évaluer les candidat•e•s sur les points détaillés plus bas.

Il y a une première partie orientée implémentation de code, et une deuxième plus orientée conception / discussion.

## Pré-requis pour cet exercice

Le candidat/la candidate doit savoir coder en Java.
Pour la version codespace/en ligne, il faut que VSCode ne soit pas un repoussoir.
Pour la version hors-ligne, il faut une version pas trop vieille de docker d'installée et Java 21+ avec Maven.

## Capacités que peut permettre d'évaluer cet exercice

- *Tu as une écoute active / tu comprends les besoins, tu poses des questions pour valider ta compréhension et challenger de manière constructive les propositions*
    - lors de la présentation de l'exercice / lecture du readme
- *Tu utilises au quotidien les concepts*
    - Craft
        - tout au long de l’exercice : fait du refacto (ou au moins argumente de ne pas en faire)
        - discussion spontanée autour des tests, du formattage/lint, nommage des variables, notions de DDD, ...
    - Devops
        - pas trop de mal avec le docker-compose
        - mentionne lui/elle-même la CI/CD, l'observabilité, le scaling, ou est capable d'en discuter si les interviewers demandent
    - Agilité
        - possibilité d’évoquer le sujet à partir du format (volontairement améliorable) de l’US dans les consignes
- *Tu sais partager et impliquer l’équipe dans son implémentation, tu es force de proposition*
    - tout au long de l'exercice, sait discuter de ce qui est en train d'être implémenté et argumenter les choix (par exemple, record vs classes, découpage et nommage des classes, BigDecimal vs float, ...)
- *Je suis curieux, je me fais guider pour explorer de nouvelles voies*
    - tout au long de l’exercice : est-ce que le candidat/la candidate pose des questions intéressées au-delà de juste pour réussir l’exercice ?
- *Tu sais réagir / t'adapter aux différentes situations*
    - une fois la première partie finie, si il reste beaucoup de temps (>25 min) : on peut demander à ce que les résultats d'évaluation soient publiés sur kafka avec l'US :
        - `As a data engineer, I want to receive product-impacts when they are evaluated in the 'product-impacts' Kafka topic in order to update what's in the datalake.`
    - sinon, on peut ajouter l'US suivante pour gérer une nouvelle règle métier ("l'acier qu'on utilise est plus polluant que la moyenne") :
        - `As an environmental expert, I want every product that contains STEEL to have an additional 50MJ impact in fossil resource in order to have a more precise footprint.`
- *Tu sais définir une architecture technique simple*
    - lors de la partie 2 :
        - les ingénieurs produit (qui sont les utilisateurs finaux) se plaignent de la lenteur de l'application - que faire pour l'améliorer ? (parler de cache, du topic kafka `product-compositions`)
        - le business veut maintenant pouvoir calculer l'impact de tous les produits. (parler de charge, de batchs, de récupération/exposition des données)

Au niveau technique :

- écriture d'un algorithme de calcul simple / gestion des précisions (double vs BigDecimal, ...) : implémentation de la règle de calcul
- gestion des cas d'erreurs / limites : le produit P059 a une liste de matériaux à `null`
- TDD : évolution de la règle métier avec l'impact aggravé du matériau STEEL
- récupération de valeurs en base SQL : partie DAO
- récupération de valeurs par API REST (configuration du client HTTP, validation des retours, ...) : partie appel de l'API product
- REST (conception des routes, définition de controllers) : partie controller
- Kafka : consommation des messages de l'API product, envoi des messages de résultat
- tests unitaires : sur la règle de calcul pour un cas simple, sur la route REST pour des tests plus compliqués à mettre en place
- observabilité : la question peut être posée à tout moment
- performance : la question peut être posée quand l'architecture de base est comprise par le candidat, et les éventuelles solutions peuvent être implémentées dès que la route de calcul est fonctionelle (à noter : dans le wiremock de la product-api, un délai simulant des lenteurs, d'une ou deux secondes a été ajouté)

En fonction de ce que l'on voudra tester chez le candidat/la candidate (incluant par exemple certains points abordés mais non approfondis en RDV2), l'entretien suivra donc des déroulés différents.
Il est conseillé de créer un nouveau repo git dédié pour le candidat/la candidate.

## Exemples de déroulés d'entretien

##### Roman et Rémi font passer l'entretien à Juliette qui a l'habitude d'IntelliJ

- 17h00 : début de l'entretien, on demande à Juliette de cloner le repo candidat et de lancer le docker-compose
- 17h02 : tour de table, Roman et Rémi se présentent, puis Juliette
- 17h07 : on vérifie que tous les services du docker-compose sont bien lancés, et on dit à Juliette de lire la consigne dans le README
- 17h15 : Juliette a fini de lire la consigne et de poser ses questions. Elle commence l'implémentation de l'algorithme d'évaluation.
- 17h35 : Juliette a fini d'implémenter. Comme il reste beaucoup de temps, Roman et Rémi lui proposent de travailler sur l'envoi des résultats dans Kafka.
- 17h45 : Juliette n'a pas fini d'implémenter la partie Kafka, Roman et Rémi enchaînent sur la 2e partie, et demandent à Juliette son avis sur la conception concernant le re-calcul global de tous les produits.
- 17h55 : Après cette discussion, tout le monde debriefe l'entretien.

##### Mohamed et Laurent font passer l'entretien à Max, qui n'est pas géné par vscode

- 17h00 : début de l'entretien, on demande à Max de cliquer sur le bouton "create codespace" du repo candidat
- 17h02 : tour de table, Mohamed et Laurent se présentent, puis Max
- 17h07 : on vérifie que tous les services du docker-compose sont bien lancés et que les extensions Java sont bien activées, et on dit à Max de lire la consigne dans le README
- 17h20 : Max a fini de lire la consigne et de poser ses questions. Il commence l'implémentation de l'algorithme d'évaluation.
- 17h45 : Max a fini d'implémenter. Comme il ne reste pas beaucoup de temps, Mohamed et Laurent enchaînent sur la 2e partie, et demandent à Max son avis sur comment améliorer les performances de l'application
- 17h55 : Après cette discussion, tout le monde debriefe l'entretien.

[![](https://mermaid.ink/img/pako:eNqNk71u2zAQgF_lwCUqEMO7BwNF3aFbgWaq1OEsnmzG_AN_krRx3id-Dr1Yj5Jl1UaGeuIdvzvyPsqvonWSxEp02j23ewwJHjaNBf4pGxNqXdVfAmFSzoLMUOjosaWldO2BwqJ1xrtIkP2vT2NdSlX94HIASZBwq2npQ3-KZNO5C4G-oxc38cHlRFX9zXjdn8wVhuPmhcyawc-PnAN5ly1B6N93msD0p6QoTNwBuwNW9Vf75BT3iVDOz5obR5Bo4whMtKfQVfX34La6fzdUDi6padtgjOwAdZs1kB3iy40kbYMiLt-Mi5K_sgeLxZqNTGaG8Dj5oABe5wgug3FcwEMp27kIMasntKkIYE65oFJ_GvSjlUpiWo52ppCOo6h_hPJJi_UxsaDI4-ThMch4dkF8MZuOw5DXBevjx2TxfksWC38-YAe183MNA88nDbs3uQtWzN5ic-4_p5oLymrocX6k-bWvs-JeGAoGleS_wWuhGpH2ZKgRK15K6pC_nUY09o1RzMn9-G1bsUoh073IvvjfKNwFNFOS77rbi1WHOnLk0f50zpzjt79fazGM)](https://mermaid.live/edit#pako:eNqNk0tu2zAQQK8y4CYqEMN7LwwUdRfdFWhWlboYiyObMX_gJ_1EuU98Dl2sQymyaiOLekXOvCE5b-Rn0TpJYiM67X62RwwJHnaNBf4pGxNqXdWfAmFSzoLMUOjosaW1dO2Jwqp1xrtIkP2PD1NdSlX94HIASZBwr2ntw3COZNPbKQT6jn65mQ8uJ6rqL8br4WyuMJySFzJrBj8-cgzkXbYEYXg9aAIznJOiMHMn7E5Y1Z_tk1N8ToRyf9Z8cASJNk7ATHsKXVV_DW6vh1dD5eISmtMGY2QHqNusgey4v7xI0j4o4vLdtCjxK3uwWm3ZyGxm3PazDwrgdY7gMhjHBdyUsp2LELN6QpuKAOaUCyoN51E_WqkkpvVkZ95SP4n6RyjftNr2iQVFbiePwyDj2QXxw2zqxyavC7b9-2TxfksWC3_eYUe1y7jGhpebxuxN7IIVs7fYEvvPrpaCshrPeBvSMu3rqLgXhoJBJflv8FyoRqQjGWrEhpeSOuRvpxGNfWEUc3LffttWbFLIdC-yL_53Cg8Bjdh0qCNH-bGH42Xn0X53bs6-_AWO-DHX)

## Résultats attendus pour le calcul de chaque produit

(Sans la règle supplémentaire de l'acier polluant)

|Produit|CO2  |Water use|Fossil Resource|
|-------|-----|---------|---------------|
|P123   |1.325|1585     |20.3           |
|P456   |2.505|189      |45.5           |
|P789   |2.775|3979.5   |52.05          |

Le produit `P059` n'a pas de material et doit donc provoquer une erreur.

Attention, dans la base les masses sont exprimées en kg, alors qu'elles sont en grammes pour la product-composition-api ! La conversion peut-être l'occasion d'échanger à propos des `BigDecimal`.
