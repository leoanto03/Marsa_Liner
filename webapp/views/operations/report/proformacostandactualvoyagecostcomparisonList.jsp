<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>

		<div class="panel-body">
			<form class="form-horizontal" name="proForm">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12" style="margin-left: 4%;">
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5">From Date <span
										style="color: red;">*</span></label>
									<div class="col-md-5">
										<div class="input-group input-append date" id="tdr_fromDate">
											<input type="text" class="form-control input-sm"
												placeholder="dd/mm/yyyy" ng-model="proformaReport.fromDate"
												name="fromDate" id="fromDate" required> <span
												class="input-group-addon add-on"> <span
												class="glyphicon glyphicon-calendar"></span>
											</span>
										</div>
									</div>
								</div>
							</fieldset>
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5">To Date <span
										style="color: red;">*</span></label>
									<div class="col-md-5">
										<div class="input-group input-append date" id="tdr_toDate">
											<input type="text" class="form-control input-sm"
												placeholder="dd/mm/yyyy" ng-model="proformaReport.toDate"
												name="toDate" id="toDate" required> <span
												class="input-group-addon add-on"> <span
												class="glyphicon glyphicon-calendar"></span>
											</span>
										</div>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<button class="btn btn-primary" ng-click="exportExcel()">
								<i class="fa fa-file-excel-o"></i>Export Excel
							</button>
							<a id="proformaExport" style="display: none"
								href="filePath/ProformaReport.xlsx"
								download="ProformaReport.xlsx"></a>

							<button class="btn btn-info" type="reset" class="btn btn-success" style="margin-left: 1%;">
								<i class="fa fa-undo"></i>Reset
							</button>
						</div>
					</div>
				</div>
				<!-- 		        <div class="form-actions"> -->
				<!-- 		         <div class="row"> -->
				<!-- 		          <div class="col-md-12 "> -->
				<!-- 		           	<button class="btn btn-primary" ng-click="exportExcel()"> -->
				<!-- 		            	<i class="fa fa-file-excel-o"></i>Export Excel		            	 -->
				<!-- 		           	</button> -->
				<!-- 		           	<a id="proformaExport" style="display:none"  -->
				<!-- 		            			href="filePath/proformaReport.xlsx" download="proformaReport.xlsx"></a> -->

				<!-- 		           	<button class="btn btn-info" type="reset" class="btn btn-success"> -->
				<!-- 		            <i class="fa fa-undo"></i>Reset -->
				<!-- 		           </button> -->
				<!-- 		          </div> -->
				<!-- 		         </div> -->
				<!-- 		        </div> -->
			</form>
		</div>
		<!-- /panel-body -->
	</div>
	<!-- /panel-default -->
</div>
<!-- /wrapper-md -->


