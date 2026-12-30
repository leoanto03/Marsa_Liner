<style type="text/css">
.textareath {
	resize: vertical;
	max-height: 124px;
}

.ngdialog-content {
	width: 80% !important;
	bottom: 60px !important;
	margin: 2 auto !important;
}
</style>
<head>  
    <script type="text/javascript" src="js/vendor/ng-ckeditor/ckeditor.js"></script>
   <script src="js/app/general/directives/smartCkEditor.js"></script>
<script>
 
    
    CKEDITOR.replace( 'editor1' );

  
</script>
  </head>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
	</div>
	<div class="panel-body">
		<form class="form-horizontal" method="POST"
			name="SurveyorNotificationBeanForm" novalidate>
			<div class="row">
				<div class="col-sm-12 col-md-12 col-lg-12">
					<fieldset>

						<div class="col-sm-12 col-md-12 col-lg-12">
		        			<label class="col-md-2 control-label">Terms & Conditions<span style="color: red;">*</span> </label>
		        				<div class="col-md-9" >
		        					<div class="btn-toolbar" data-role="editor-option" data-target="#editor">
				                			<!-- <textarea data-smart-ck-editor class="form-control input-sm" name="details" id="details" data-ng-model="manageEvent.details" data-message-id="details" ></textarea> -->
				                			
				                			<textarea cols="100" id="editor1" name="editor1" rows="20" data-ng-model="freightReport.terms" data-message-id="mailcontent"  ></textarea>
				                			<br>			
									</div>
		        				</div>
		        				</div>

					</fieldset>
				</div>

			</div>

			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">

						<button class="btn btn-success"
							ng-click=saveTerms() type="button">
							<i class="fa fa-save"></i> Save
						</button>

						<button class="btn btn-danger" type="reset"
							class="btn btn-success" ng-click="cancel()">
							<i class="fa fa-close"></i> Close
						</button>
					</div>
				</div>
			</div>
		</form>

	</div>
</div>

