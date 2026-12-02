import { expect, test } from '@playwright/test'

test('la page d\'accueil s\'affiche', async ({ page }) => {
  await page.goto('/')
  await expect(page.getByRole('heading', { name: 'Flobaet' })).toBeVisible()
})

test('le frontend ne reçoit pas de données sans authentification', async ({ page }) => {
  // L'API exige une authentification : sans identifiants, le front affiche l'état d'erreur.
  await page.goto('/')
  await expect(page.getByText('API indisponible')).toBeVisible()
})
