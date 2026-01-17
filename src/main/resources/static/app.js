// 検索フォームの値が変わるたびに呼ばれる関数
function search(event) {
  // 検索フォームに入力された値をイベントオブジェクトから取得する
  const words = event.target.value;

  // メンバー一覧を表現する要素を取得する
  const memberList = document.getElementById('goodslist');

  // APIのURLを作成する
  const url = '/api/goods/' + words;

  // JavaScriptからサーバと通信するためのオブジェクト
  const xhr = new XMLHttpRequest();

  // リクエストを初期化する
  xhr.open('GET', url, true);

  // load（通信完了）イベントに関数を登録する
  // この関数（第2引数）は登録された時点では実行されない
  xhr.addEventListener('load', function () {
    // サーバからのレスポンス（文字列）をJSONに変換する
    const goods = JSON.parse(xhr.responseText);
    // メンバー一覧を書き換える
    let html = '';
    goods.forEach(function (item) {
	// isAdmin が true の時だけ aタグ（編集ボタン）を作成する
	 const editButton = isAdmin 
	 ? `<a href="/edit/${item.id}" class="btn btn-primary btn-sm">編集</a>` 
	 : '';
      html += `
		    <li class="list-group-item d-flex justify-content-between align-items-center">
		      <span>${item.name} (${item.effect})</span>
			  ${editButton}
		    </li>
		  `;
    });
    memberList.innerHTML = html;
  });

  // リクエスト発行
  xhr.send();
}

// HTMLの読み込みが完了したタイミングで実行される関数を登録する
window.onload = function () {
  // 検索フォーム要素を取得する
  const wordsInput = document.getElementById('words');
  // inputイベントに上で定義したsearch関数を登録する
  wordsInput.addEventListener('input', search, false);
}