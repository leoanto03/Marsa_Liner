
<style>
.ngdialog-overlay {
	
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 85%;
	position: absolute;
	top: 20%;
	left: 10%;
	margin: 0 auto;
}
</style>
<div class="wrapper-md">

	<div class="panel-body float-left padding-0">
		<h3>Allocate DF BL's</h3>
		<div class="row">
			<div class="col-sm-12 col-md-4 col-lg-4">
				<fieldset>
					<div class="form-group">
						<label class="col-md-5 control-label bold">Invoice No</label>
						<div class="col-md-7">
							<label class="form-label-control"
								ng-bind="generalinvoice.invoiceNo"></label>
						</div>
					</div>
				</fieldset>
			</div>
			<div class="col-sm-12 col-md-4 col-lg-4">
				<fieldset>
					<div class="form-group">
						<label class="col-md-2 control-label"> BL </label>
						<div class="col-md-10">
							<ui-select multiple ng-model="generalinvoice.dfbls"
								ng-property="generalinvoice.dfbls"
								search-enabled="searchEnabled" ng-disabled="disabled" id="dfbl"
								friendly-name="BL" validation="required" theme="select2"
								name="dfbl" style="width: 300px; !important"> <ui-select-match
								placeholder="Select...">{{$item.text}} </ui-select-match> <ui-select-choices
								repeat="r.id as r in DFblNos| filter: $select.search">{{r.id}}
							</ui-select-choices> </ui-select>
						</div>
					</div>

				</fieldset>

			</div>
			
				<div class="col-sm-12 col-md-4 col-lg-4">
				<fieldset>
					<div class="form-group">
						<label class="col-md-2 control-label"> Loading No </label>
						<div class="col-md-10">
							<ui-select multiple ng-model="generalinvoice.dflos"
								ng-property="generalinvoice.dflos"
								search-enabled="searchEnabled" ng-disabled="disabled" id="dflo"
								friendly-name="LO" validation="required" theme="select2"
								name="dflo" style="width: 300px; !important"> <ui-select-match
								placeholder="Select...">{{$item.text}} </ui-select-match> <ui-select-choices
								repeat="r.id as r in DFloNos| filter: $select.search">{{r.id}}
							</ui-select-choices> </ui-select>
						</div>
					</div>

				</fieldset>

			</div>
			<div class="row">
				<br>
			</div>


			<div align="center">
				<div class="row">
					<div class="col-md-12">
						<div class="form-group ">
							<button class="btn btn-success"
								ng-click="saveAllocatedDFBL(generalinvoice)" type="button">Submit</button>
							<button class="btn btn-danger" ng-click="cancelng()"
								type="button">Cancel</button>
						</div>

					</div>
				</div>
			</div>

			<div class="row">
				<br>
			</div>

		</div>
		<footer class="panel-footer"> </footer>
	</div>
</div>
