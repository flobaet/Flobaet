import { expect, test } from '@playwright/test'

const API = 'http://localhost:8080'
const basic = (u: string, p: string) => 'Basic ' + Buffer.from(`${u}:${p}`).toString('base64')

test.describe('API sécurisée', () => {
  test('/api/hello renvoie 401 sans authentification', async ({ request }) => {
    const res = await request.get(`${API}/api/hello`)
    expect(res.status()).toBe(401)
  })

  test('/api/hello renvoie 401 avec de mauvais identifiants', async ({ request }) => {
    const res = await request.get(`${API}/api/hello`, {
      headers: { Authorization: basic('user', 'wrong') },
    })
    expect(res.status()).toBe(401)
  })

  test('/api/hello renvoie le message avec des identifiants valides', async ({ request }) => {
    const res = await request.get(`${API}/api/hello`, {
      headers: { Authorization: basic('user', 'user') },
    })
    expect(res.status()).toBe(200)
    expect(await res.json()).toEqual({ message: 'Hello from Spring Boot' })
  })

  test('/actuator/health est public', async ({ request }) => {
    const res = await request.get(`${API}/actuator/health`)
    expect(res.status()).toBe(200)
  })
})

test('Swagger UI est accessible', async ({ page }) => {
  await page.goto(`${API}/swagger-ui.html`)
  await expect(page.locator('.swagger-ui').first()).toBeVisible()
  await expect(page.getByRole('heading', { name: /Flobaet API/ })).toBeVisible()
})
