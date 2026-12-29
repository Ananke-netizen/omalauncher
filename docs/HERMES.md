# Hermes on the home server

Omalauncher keeps two separate Hermes entries:

- **Hermes** is the local Linux coding agent. It keeps the existing installer, terminal commands, and Voice ACP integration.
- **Hermes (Pi)** is a remote prompt-bar agent. It sends a query through the guest SSH wrapper to `omalauncher-ask.sh` on the Pi, which delivers it to Hermes' Bot Chat. The answer is pushed to the official Hermes app.

Install Linux first, then install **Hermes (Pi)** from Settings > Agents. The optional `hermes-ssh-1` bootstrap step creates a guest key and prints the public key to paste into the Pi's `~/.ssh/authorized_keys`. The wrapper uses BatchMode, so it never prompts for a password.

The wrapper is bound at `/root/.local/share/omalauncher/bin/hermes-remote` in the guest. Remote asks are headless for both Enter and hold-to-talk. Linux terminal, widget, and system-update work excludes remote agents and continues to use local agents.

The Pi-side delivery script is `scripts/omalauncher-ask.sh`. It uses the local Hermes installation and `~/scripts/inbox-push`; no cloud image, video, or model API is involved.
