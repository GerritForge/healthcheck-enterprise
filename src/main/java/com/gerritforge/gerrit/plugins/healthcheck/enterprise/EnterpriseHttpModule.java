// Copyright (C) 2026 GerritForge, Inc.
//
// Licensed under the BSL 1.1 (the "License");
// you may not use this file except in compliance with the License.
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.gerritforge.gerrit.plugins.healthcheck.enterprise;

import com.google.gerrit.server.config.GerritIsReplica;
import com.google.inject.Inject;
import com.googlesource.gerrit.plugins.healthcheck.HttpModule;

public class EnterpriseHttpModule extends HttpModule {

  @Inject
  public EnterpriseHttpModule(@GerritIsReplica boolean isReplica) {
    super(isReplica);
  }

  @Override
  protected void configureServlets() {
    super.configureServlets();
    install(new com.gerritforge.gerrit.plugins.bsl.HttpModule());
  }
}
