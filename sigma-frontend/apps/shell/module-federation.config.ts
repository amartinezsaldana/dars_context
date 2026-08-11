import { ModuleFederationConfig } from '@nx/module-federation';

const config: ModuleFederationConfig = {
  name: 'shell',
  remotes: [
    'home',
    'components',
    'widgets',
    'microfrontend',
    'mfe-login',],
};

export default config;