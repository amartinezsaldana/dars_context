import { init, registerRemotes } from '@module-federation/enhanced/runtime';


const options = {
  name: 'shell', // nombre de tu host
  remotes: [
    {
      name: 'mfe-login', // remoteName tal como lo declaraste en module-federation.config.ts
      entry: 'http://localhost:4401/mf-manifest.json',
    }
  ]
};
init(options);

fetch('/assets/mf-manifest.json')
  .then(res => res.json())
  .then(definitions => registerRemotes(definitions))
  .then(() => import('./bootstrap'))
  .catch(err => console.error(err));


