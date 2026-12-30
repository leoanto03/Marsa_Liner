<style>
.ngdialog-content{
width: 81% !important;
  bottom: 160px !important;
  margin: 0 auto !important;
}
</style>

<div class="modal-header"> {{headerName}} </div>
<div class="row">
<div class="width_97 m-n-auto">
	<iframe title='YouTube video player' class='booking-request-video-player' type='text/html'
        width='1024' height='500'  ng-src="{{helpVideoPath}}"
        type='application/x-shockwave-flash' allowscriptaccess='always' allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>