const { test, expect } = require("@playwright/test");

test("loads existing feedback and submits a new entry", async ({ page }) => {
  await page.goto("/");
  await expect(page.getByRole("heading", { name: "Patient Feedback Box" })).toBeVisible();
  await expect(page.getByText(/Nimal Perera/)).toBeVisible();

  const uniqueName = `Kasun E2E ${Date.now()}`;
  await page.getByPlaceholder(/Patient Name/i).fill(uniqueName);
  await page.getByPlaceholder(/Feedback message/i).fill("Automated E2E verification");
  await page.getByRole("button", { name: /Submit Feedback/i }).click();

  await expect(page.getByRole("status")).toContainText(/Feedback submitted/i);
  await page.reload();
  await expect(page.getByText(uniqueName)).toBeVisible();
});