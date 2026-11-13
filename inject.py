import json, os, shutil

cfg = json.load(open('capacitor.config.json', encoding='utf8'))
pkg = cfg['appId']
base = 'android/app/src/main'
pkgdir = os.path.join(base, 'java', *pkg.split('.'))
os.makedirs(pkgdir, exist_ok=True)

for f in os.listdir('native'):
    if f.endswith('.java'):
        s = open(os.path.join('native', f), encoding='utf8').read().replace('__PKG__', pkg)
        open(os.path.join(pkgdir, f), 'w', encoding='utf8').write(s)
print('java ok:', pkgdir)

bg = 'android/app/build.gradle'
g = open(bg, encoding='utf8').read()
if 'play-services-auth' not in g:
    g += '\n\ndependencies {\n    implementation "com.google.android.gms:play-services-auth:21.2.0"\n}\n'
    open(bg, 'w', encoding='utf8').write(g)
    print('play-services-auth ok')
