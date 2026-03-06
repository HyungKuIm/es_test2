import json
import sys
from opensearchpy import OpenSearch

# OpenSearch 클라이언트 설정
try:
    es = OpenSearch(
        hosts=[{'host': 'localhost', 'port': 9200}],
        http_compress=True,
        use_ssl=False,         # 보안 설정을 끈 경우
        verify_certs=False
    )
except Exception as e:
    print(f"Error connecting to OpenSearch: {e}")
    exit(1)

# 기본값 설정
searchTxt = ''


# 인자 개수 확인 후 값 설정
if len(sys.argv) > 1:
    searchTxt = sys.argv[1]

if searchTxt.strip() != '':
    query = {
        "query": {
            "match": {
                "title.nori": searchTxt
            }
        },
        "sort": [
            {
                "title": {
                    "order": "asc"
                }
            }
        ]
    }

# 검색 쿼리 실행
response = es.search(index="library", body=query, size=500)'=

# 파이썬 리스트 내포
# https://devpouch.tistory.com/76
results = [
    {
        "id": int(hit['_id']),
        "title": hit['_source'].get('title', 'N/A'),
        "price": hit['_source'].get('price', 0)
    }
    for hit in response['hits']['hits']
]

# JSON 배열 형태로 출력
# print(results)

# 파이썬 객체(리스트, 딕셔너리)를 json형식의 문자열로 변환하여 출력함
# https://pythonaiclarifydoubts.com/python-json-dump/
print(json.dumps(results, ensure_ascii=False, indent=2))
