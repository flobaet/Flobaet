# Moteur de calcul `be.flobaet.pricing`

## Rôle
Librairie de calcul actuariel pure : sans état, sans base de données et sans Spring. Spring reste cantonné à la couche API (`controller/`, `service/`, `config/`), qui appelle ce package ; l'inverse est interdit.

La règle « aucune classe de `be.flobaet.pricing..` ne dépend d'une classe de Spring » est vérifiée par le test d'architecture `PricingArchitectureTests` (ArchUnit), exécuté par `make test`.

## Sous-packages
| Package | Rôle |
|---|---|
| `rate` | Taux techniques et facteurs d'actualisation. |
| `mortality` | Tables de mortalité. |
| `annuity` | Rentes viagères et certaines. |
| `insurance` | Valeurs actuelles d'assurances. |
| `premium` | Primes. |
| `reserve` | Provisions mathématiques. |
| `interpolation` | Interpolation aux âges et durées non entiers. |
| `slice` | Découpage d'un contrat en tranches. |

## Notations
> **À confirmer** : ces notations suivent les conventions actuarielles usuelles. Elles doivent être confirmées par rapport au document de spécification de référence, qui n'est pas dans le dépôt.

| Lettre | Sens |
|---|---|
| `x` | Âge entier de la première tête assurée. |
| `y` | Âge entier de la seconde tête assurée. |
| `n` | Durée du contrat ou des paiements, en années. |
| `m` | Durée de différé, en années. |
| `k` | Indice d'année entière ; durée de vie résiduelle entière. |
| `t` | Temps écoulé depuis la souscription (ex. provision au temps `t`). |
| `i` | Taux technique annuel. |
| `u` | Fraction d'année, `0 ≤ u < 1`, pour l'interpolation. |
| `v` | Facteur d'actualisation, `v = 1/(1+i)`. |
