<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal">
				<div class="row book-widget-row">
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label"
										style="margin-left: -55px;">User <span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<selectivity list="userList" property="userBean.user"
											name="user" object="user"></selectivity>


									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label"
										style="margin-left: -70px;">Company <span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<selectivity list="companyList"
											property="userBean.companyCode" name="company"
											object="companyCode"></selectivity>
									</div>

								</div>
							</fieldset>
						</div>
					</div>
					<div class="col-sm-12 col-md-6 col-lg-10">
						<fieldset>

							<div class="form-group" style="margin-left: 265px;">
								<label class="col-md-4 control-label">FILE</label>
								<div class="col-md-4">
									<input type="file" class="form-control btn-primary"
										name="excelfile" id = "formReset"
										onchange="angular.element(this).scope().uploadFile(this)"
										accept=".edi,.txt,.xls,.xlsx" />
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<div class="text-center">
					<div class="row ">
						<div class="col-md-12 ">

							<button class="btn btn-primary" type="button"
								ng-click="uploadFileUpload()" tooltip="Import">Upload</button>
							<!-- <a id="tbPdfExport" stype="display:none"
								href="filePath/Bapliefile.xls" download="Bapliefile.xls"></a> -->
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>

<script type="text/ng-template" id="popUpCheck">
<div class="padding-0">
<div class="panel panel-default padding-0">
 <div class="panel-heading font-bold">CONFIRMATION</div>
 <div class="panel-body">
  <div>User Have Rights Already For These Forms, Are You Wish To Overwrite It!</div>
  <div class="form-actions">
   <div class="row">
    <div class="col-md-12">
     <button ng-model="add" class="btn btn-success" type="submit" class="btn btn-success" ng-click="confirm()">
      <i class="fa fa-check"></i>
      Yes
     </button>
     <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="closeThisDialog('button')">
      <i class="fa fa-close"></i>
      No
     </button>
    </div>
   </div>
  </div>
 </div>
</div>
</div>
</script>
