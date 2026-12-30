<style>
 .example {
    padding: 10px;
    border: 1px solid #ccc;
}
#drop_zone {
    border: 2px dashed #bbb;
    -moz-border-radius: 5px;
    -webkit-border-radius: 5px;
    border-radius: 5px;
    padding: 25px;
    text-align: center;
    font: 20pt bold'Vollkorn';
    color: #bbb;
}
#drop_zone:hover {
    border: 2px dashed #666666;
    color: #666666;
}
.thumb {
    height: 75px;
    border: 1px solid #000;
    margin: 10px 5px 0 0;
}
#progress_bar {
    margin: 10px 0;
    padding: 3px;
    border: 1px solid #000;
    font-size: 14px;
    clear: both;
    opacity: 0;
    -o-transition: opacity 1s linear;
    -moz-transition: opacity 1s linear;
    -webkit-transition: opacity 1s linear;
    -ms-transition: opacity 1s linear;
}
#progress_bar.loading {
    opacity: 1.0;
}
#progress_bar .percent {
    background-color: #99ccff;
    height: auto;
    width: 0;
}
#byte_content {
    margin: 5px 0;
    max-height: 100px;
    overflow-y: auto;
    overflow-x: hidden;
}
#byte_range {
    margin-top: 5px;
}

</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form"
		style="border: 0px solid Red">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body" style="border: 0px solid Red">


			<form class="form-horizontal" name="bunkerRequestAddForm" novalidate>
				<div class="row" style="border: 0px solid Red">
					<div class=" col-lg-12" style="border: 0px solid Red">
						<div class="col-lg-4" style="border: 0px solid Red">

							<!--  label for  RequisitionDate -->
							<div class="form-group" style="border: 0px solid Red">
								<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label"
										style="border: 0px solid Red; text-align: right">
										Year <span style="color: red;">*</span>
									</label>
								</div>
								<div class="col-md-6">
									<select class="form-control input-sm"
											data-ng-model="clApproval.year"
											ng-options="y for y in yearsListDrop"></select>
								</div>
							</div>
							<div class="form-group">
								<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label"> Date </label>
								</div>
								<div class="col-md-6">
									<ng-bs3-datepicker
										data-ng-model="clPeriodListDtl.lohDate"
										id="lohDate" name="Date"
										form-name="bunkerRequestAddForm"
										friendly-name="Date"
										validation="date_picker|required" />
								</div>
							</div>
							<div class="form-group">
								<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label"> Invoice No <span
										style="color: red;">*</span>
									</label>

								</div>
								<div class="col-md-6">
									<input type="text" class="text-right form-control input-sm"
										name="Invoice No"
										ng-model="clPeriodListDtl.invoiceNo" />
								</div>
							</div>
						</div>

						<div class="col-lg-4" style="border: 0px solid Green;">

							<!--  label for  Vessel Type-->
							<div class="form-group" style="border: 0px solid Red">
								<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label"
										style="border: 0px solid Red; text-align: right">
										Vessel <span style="color: red;">*</span>
									</label>
								</div>
								<div class="col-md-6">
									<selectivity list="clVesselList" id="vesselName" name="Vessel"
										property="clPeriodListDtl.vesselName"
										ng-model="clPeriodListDtl.vesselName" validation="required"
										friendly-name="Vessel" form-name="bunkerRequestAddForm"></selectivity>
								</div>
							</div>
							<!--  label for  Vessel Type-->
							<div class="form-group">
								<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label"> Calc. Amount </label>
								</div>
								<div class="col-md-6">
									{{clPeriodListDtl.pamount | number :
											2}}
								</div>
							</div>
							<div class="form-group">
								<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label"> Instalment <span
										style="color: red;">*</span>
									</label>

								</div>
								<div class="col-md-6">
									<selectivity list="instalment" id="instalment" name="instalment"
										property="clPeriodListDtl.instalment"
										ng-model="clPeriodListDtl.instalment" validation="required"
										friendly-name="instalment" form-name="bunkerRequestAddForm"></selectivity>
								</div>
							</div>
						</div>
						<div class="col-lg-4" style="border: 0px solid Green;">
							<div class="form-group">
								<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label"> Type </label>
								</div>
								<div class="col-md-6">
									<selectivity list="periodList" id="quarter"
										name="Quarter"
										property="clPeriodListDtl.quarter"
										ng-model="clPeriodListDtl.quarter"
										validation="required" friendly-name="Quarter"
										form-name="bunkerRequestAddForm"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label"> Actual Amount </label>
								</div>
								<div class="col-md-6">
									<input type="text"
											ng-model="clPeriodListDtl.amount" class="form-control"
											ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
											ng-keyup="checkAMtVal(clPeriodListDtl)">
								</div>
							</div>
							<!--  label for  Vessel Type-->
							<div class="form-group">
								<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label"> Remarks </label>
								</div>
								<div class="col-md-6">
									<textarea class="form-control input-sm" data-ng-model="clPeriodListDtl.remarks"></textarea>
								</div>
							</div>
						</div>
					</div>
				</div>

				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="form-group">
							<label class="col-md-3 control-label">File Upload </label>
							<div class="col-md-7">
								<div class="example">
									<input type="file" style="width: 0px; height: 0%;" id="files1"
										name="files1[]" multiple />
									<div id="drop_zone"
										onclick="dropzone=true; document.getElementById('files1').click();/*click on hidden input button onclick by this div*/">Drop
										files here or click to upload</div>
									<button onclick="abortRead();">Cancel loading files</button>
									<div id="progress_bar">
										<div class="percent">0%</div>
									</div>
									<output id="file_list3"></output>
								</div>
							</div>
							<div class="col-md-2">
							</div>
						</div>
					</div>
				</div>

				<!--Button div start-->
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" ng-click="save()">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-danger" ng-click="cancel()" type="button">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>

