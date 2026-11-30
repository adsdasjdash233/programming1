// ... 생략 ...

// 생성 기능
const createButton = document.getElementById('create-btn');

if (createButton) {
    createButton.addEventListener('click', event => {
        fetch('/api/articles', {
            method: 'POST',
            headers: {
                "Content-Type": "application/json",
            },
            body: JSON.stringify({
                title: document.getElementById('title').value,
                content: document.getElementById('content').value
            })
        })
            .then(response => {
                if (!response.ok) {
                    throw new Error('등록에 실패했습니다.');
                }
                alert('등록 완료되었습니다.');
                location.replace('/articles');
            })
            .catch(error => {
                alert(error.message);
            });
    });
}