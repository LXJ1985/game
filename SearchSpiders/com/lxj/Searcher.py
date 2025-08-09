import requests
from bs4 import BeautifulSoup
import re
import ast

soup = BeautifulSoup("<div><h1>Title</h1><p>Content</p></div>", "html.parser")
url = "https://tools.liumingye.cn/music/#/playlist/25237?name=%E6%AC%A7%E7%BE%8E%E7%B3%BB+|+%E6%AD%8C%E8%8D%92%E6%82%A3%E8%80%85%E5%BF%85%E5%A4%87%E8%89%AF%E8%8D%AF"


def get_page(url):
    headers = {
        "User-Agent": "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/58.0.3029.110 Safari/537.3"
    }
    response = requests.get(url, headers=headers)
    # response = requests.get(url)
    if response.status_code == 200:
        return response.text
    else:
        print(f"Failed to fetch {url}, HTTP status code: {response.status_code}")


def extract_js_filenames(input_string):
    # 定义正则表达式，匹配所有的 *.js 字符串
    pattern = r'https?:\/\/[^\.]*\.js'
    # 使用re.findall()函数查找匹配项
    js_filenames = re.findall(pattern, input_string)
    # 返回匹配项列表
    return js_filenames


def extract_html_filenames(input_string):
    # 打开 HTML 文件
    with open('example.html', 'r') as file:
    # 读取文件内容
    html = file.read()

# 打印解析后的 HTML 内容
print(html)

html = get_page(url)
txt_js = open(html)

# with open('example.js', 'r') as f:
#     js_code = f.read()
#
# ast_tree = ast.parse(js_code)

print(html)
print(txt_js)
