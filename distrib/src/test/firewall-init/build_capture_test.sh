#!/bin/bash
#
# Copyright (c) 2026 Eurotech and/or its affiliates and others
#
# This program and the accompanying materials are made
# available under the terms of the Eclipse Public License 2.0
# which is available at https://www.eclipse.org/legal/epl-2.0/
#
# SPDX-License-Identifier: EPL-2.0
#
# Contributors:
#  Eurotech
#

script_dir="$(cd "$(dirname "$0")" && pwd)"
firewall_init="$script_dir/../../main/resources/scripts/firewall.init"

FIREWALL_INIT_LIB_ONLY=1 source "$firewall_init"

if ! declare -f build_capture > /dev/null; then
    echo "build_capture is not defined" >&2
    exit 1
fi

if ! build_capture "$script_dir/before.v4" "$script_dir/after.v4" | diff -u "$script_dir/expected.v4" -; then
    echo "build_capture output does not match expected.v4" >&2
    exit 1
fi
