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
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
	</div>
	<div class="panel-body">
		<form class="form-horizontal" method="POST"
			name="ProformaDtlBeanForm" novalidate>
			<div class="row">
				<div class="col-sm-12 col-md-12 col-lg-12">
					<fieldset>
						<div class="form-group">
							<label class="col-md-4 control-label"> Invoice NO <span
								style="color: red;"></span>
							</label>
							<div class="col-md-5">
								<textarea ng-model="objProformaDtl.invoiceNo"
									id="invoiceNo" name="invoiceNo"
									class="form-control custom-scroll width_100 textareath"
									rows="1" maxlength="800" friendly-name="invoiceNo"
									validation="required"   ng-disabled="objProformaDtl.invoiceNo != '' ">
			            </textarea>
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-4 control-label"> Booking Id <span
								style="color: red;"></span>
							</label>
							<div class="col-md-5">
								<textarea ng-model="objProformaDtl.blno"
									id="blno" name="blno"
									class="form-control custom-scroll width_100 textareath"
									rows="1" maxlength="800" friendly-name="blno"
									validation="required"   ng-disabled="objProformaDtl.blno != '' ">
			            </textarea>
							</div>
						</div>
						
						<div class="form-group">
							<label class="control-label col-md-4"> Reason <span
								style="color: red;">*</span>

							</label>
							<div class="col-md-5">
							<selectivity list="reasonList" property="objProformaDtl.reason"
											id="reason" name="reason"
											ng-model="objProformaDtl.reason" 
											friendly-name="reason"></selectivity>
							</div>
						</div>
												
						
						
						<div class="form-group">
							<label class="control-label col-md-4"> Remarks <span
								style="color: red;">*</span>

							</label>
							<div class="col-md-5">
								<textarea data-ng-model="objProformaDtl.remarks"
									id="remarks" name="remarks"
									class="form-control custom-scroll width_100 textareath"
									rows="4"   maxlength="800" friendly-name="remarks" >
			            </textarea>
							</div>
						</div>


					</fieldset>
				</div>
				 
			</div>

			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">

						<button class="btn btn-success"
							ng-click=deactiveInvoice(objProformaDtl)
							type="button">
							<i class="fa fa-trash"></i> Deactivate Invoice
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

