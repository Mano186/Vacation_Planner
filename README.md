# Vacation Planner

## Run the application with Docker Desktop

The JavaFX desktop application and its MySQL database both run in Docker. The
JavaFX window is available in your browser through noVNC.

1. Start Docker Desktop.
2. In PowerShell, from the project folder, create the local environment file:

   ```powershell
   Copy-Item .env.example .env
   ```

   Change the passwords in `.env` before using this beyond local development.
3. Build and start the application and database:

   ```powershell
   docker compose up --build -d
   docker compose ps
   ```

4. Open **http://localhost:6080/vnc.html?autoconnect=true&resize=scale**.

Compose initializes the application tables on the first database startup and
stores database files in the `mysql-data` volume. Register a user using the
Create account button, then use Log in. The Admin button on the home screen
opens admin sign-in; use Cancel or Escape to return. The Admin table is empty
until an administrator is added to the database.

To see startup output:

```powershell
docker compose logs -f app
```

To stop the containers while keeping database data:

```powershell
docker compose down
```

To stop the containers and permanently delete the database data:

```powershell
docker compose down -v
```

If host port 6080 or 3307 is already in use, change `APP_PORT` or `MYSQL_PORT`
in `.env`. The application connects to MySQL over Docker's private network and
does not use the published host database port.

## Publish with GitHub Actions

The **Build and publish Docker image** workflow builds the app (including its
Maven tests) on pull requests to `master` or `main`. Pushes to either branch
publish `ghcr.io/mano186/vacation_planner:latest` to GitHub Container Registry,
and version tags such as `v1.0.0` publish a matching image tag. You can also
start the workflow manually from the repository's **Actions** tab.

The workflow uses the repository-provided `GITHUB_TOKEN`; no registry secret
needs to be added. In the repository's **Packages** settings, make the
container package public if Docker Desktop should pull it without
authentication. Otherwise, sign in to GHCR before pulling.

After a successful publish, use this on your computer to deploy the published
image together with MySQL:

```powershell
docker compose pull app
docker compose up -d
```

For private packages, first authenticate with a GitHub token that has
`read:packages`:

```powershell
docker login ghcr.io -u YOUR_GITHUB_USERNAME
```

Enter the token when prompted; do not put it in a command or commit it to the
repository. GitHub Actions publishes the image but cannot directly control
Docker Desktop running on your computer.
