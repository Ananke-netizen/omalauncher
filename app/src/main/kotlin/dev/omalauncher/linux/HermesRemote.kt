package dev.omalauncher.linux

const val HERMES_REMOTE_BIN = "hermes-remote"
const val GUEST_WRAPPER_DIR = "/root/.local/share/omalauncher/bin"

val HERMES_WRAPPER =
    """
#!/bin/bash
host=${'$'}{HERMES_SSH_HOST:-raspberrypi}
if ! command -v ssh >/dev/null 2>&1; then
    echo "hermes: needs openssh in Arch Linux - install it with: pacman -Syu openssh" >&2
    exit 127
fi
if ! ssh -o BatchMode=yes -o ConnectTimeout=6 "${'$'}host" true 2>/dev/null; then
    echo "hermes: can't reach '${'$'}host' over ssh without a password." >&2
    echo "  Is Tailscale up, and is this phone's key in ${'$'}host:~/.ssh/authorized_keys?" >&2
    echo "  Check by hand: ssh ${'$'}host" >&2
    exit 1
fi
[ "${'$'}{1:-}" = "-q" ] && shift
printf '%s\n' "${'$'}*" | ssh "${'$'}host" 'export PATH=${'$'}HOME/.local/bin:${'$'}PATH
ask="${'$'}HOME/scripts/omalauncher-ask.sh"
if [ ! -x "${'$'}ask" ]; then
    echo "hermes: missing ${'$'}ask on the server" >&2
    exit 1
fi
qf="${'$'}(mktemp /tmp/omalauncher-query.XXXXXX)"
cat > "${'$'}qf"
setsid "${'$'}ask" "${'$'}qf" >/dev/null 2>&1 &
true' && echo "sent to Hermes — answer lands in the Hermes app"
""".trimIndent() + "\n"
