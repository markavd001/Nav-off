import json,urllib.parse as up,urllib.request as ur,io,html,re,time
from pathlib import Path
from PIL import Image,ImageDraw,ImageOps
names=json.loads(Path('photos/names.json').read_text())
out=Path('bundle');out.mkdir(exist_ok=True)
def get(url):
 req=ur.Request(url,headers={'User-Agent':'DeckMateTraining/0.7 (https://github.com/markavd001/Nav-off)'})
 return ur.urlopen(req,timeout=20).read()
def clean(s):return ' '.join(html.unescape(re.sub('<[^>]*>','',s)).split())
sheet=Image.new('RGB',(960,18*124),'#102539')
draw=ImageDraw.Draw(sheet)
meta={}
for k in range(0,len(names),6):
 batch=names[k:k+6]
 query=up.urlencode(dict(action='query',titles='|'.join('File:'+x for x in batch),prop='imageinfo',iiprop='url|extmetadata',iiurlwidth=960,format='json',formatversion=2,redirects=1))
 data=json.loads(get('https://commons.wikimedia.org/w/api.php?'+query))['query']
 pages={p['title']:p for p in data['pages']}
 aliases={x['from']:x['to'] for key in ['normalized','redirects'] for x in data.get(key,[])}
 for i,name in enumerate(batch,k):
  try:
   title='File:'+name
   for _ in range(3):title=aliases.get(title,title)
   info=pages[title]['imageinfo'][0]
   md=info['extmetadata']
   lic=clean(md['LicenseShortName']['value'])
   author=clean(md.get('Artist',{}).get('value',''))
   assert re.fullmatch(r'CC BY(-SA)? [1-4]\.0|CC BY(-SA)? 2\.5|CC0( 1\.0)?|Public domain',lic,re.I) and (author or lic in ['Public domain','CC0']),lic
   img=ImageOps.exif_transpose(Image.open(io.BytesIO(get(info.get('thumburl') or info['url'])))).convert('RGB')
   img.thumbnail((1080,1080))
   img.save(out/f'p{i:02}.jpg',quality=85,optimize=True)
   meta[str(i)]=[title,author,lic,md.get('LicenseUrl',{}).get('value',''),info['descriptionurl']]
   img.thumbnail((156,100));x=i%6*160;y=i//6*124;sheet.paste(img,(x,y));draw.text((x,y+101),str(i),fill='white')
  except Exception as err:print('FAILED',i,name,str(err),flush=True)
  time.sleep(.25)
sheet.save('review.jpg',quality=90)
(out/'credits.json').write_text(json.dumps(meta,ensure_ascii=False))
print('Ready:',len(meta))
