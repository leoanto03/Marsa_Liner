<style>
.ngdialog-content {
	width: 74% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}

.booking-request-video-player {
	width: 100%;
	height: 480px;
	margin: 0 auto;
}
label {
  margin-left: -3px;
}

</style>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb in line-block padding-left-10">
				<li><a>Operations</a></li>
				<li><a x-ui-sref="app.operations.loading">Loading</a></li>
				<li><a
					x-ui-sref="app.operations.loading.transhipmentLoadingSummary">Transhipment
						Loading Summary</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<form class="form-horizontal" name="transhipmentLoadingSummaryForm"
				role="form"
				ng-submit="exportData(transhipmentLoadingSummaryForm,transhipmentLoadingSummary)"
				novalidate>

				<div class="row book-widget-row">
					<div class="col-sm-10 col-md-5 col-lg-5">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">Vessel</label>
								<div class="col-md-7">
									<!-- <selectivity list="vesselList"
										property="transhipmentLoadingSummary.vessel" id="vessel"
										object="vessel"></selectivity> -->
									<selectivity list="vesselList"
										property="transhipmentLoadingSummary.vessel" id="vessel_id"
										ng-model="transhipmentLoadingSummary.vessel" name="vessel_id"
										friendly-name="VESSEL"
										form-name="transhipmentLoadingSummaryForm"></selectivity>

								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-10 col-md-5 col-lg-5">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">Voyage</label>
								<div class="col-md-7">
									<selectivity list="voyageList"
										property="transhipmentLoadingSummary.voyage" id="voyage"
										ng-model="transhipmentLoadingSummary.voyage" name="voyage_id"
										friendly-name="VOYAGE"
										form-name="transhipmentLoadingSummaryForm"></selectivity>

								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-10 col-md-5 col-lg-5">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">POT</label>
								<div class="col-md-7">
									<selectivity list="potList"
										property="transhipmentLoadingSummary.pot" id="pot"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-10 col-md-5 col-lg-5">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">POL</label>
								<div class="col-md-7">
									<selectivity list="polList"
										property="transhipmentLoadingSummary.pol" id="pol"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-10 col-md-5 col-lg-5">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">FPOD</label>
								<div class="col-md-7">
									<selectivity list="fpodList"
										property="transhipmentLoadingSummary.fpod" id="fpod"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-10 col-md-5 col-lg-5">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">MLO</label>
								<div class="col-md-7">
									<selectivity list="customerList"
										property="transhipmentLoadingSummary.mlo" id="mlo"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-10 col-md-5 col-lg-5">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">Type
									of container</label>
								<div class="col-md-7">
	
								
									<input type="radio" name="typeofcontainer" value="laden"  > &nbsp; Laden&nbsp;
									<input type="radio" name="typeofcontainer" value="empty" >  &nbsp;Empty&nbsp;
									<input type="radio" name="typeofcontainer" value="both"> &nbsp; Both&nbsp;
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-10 col-md-5 col-lg-5">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">No
									of installment</label>
								<div class="col-md-7">
								<input type="text"   name="noofinstallment" ng-model="transhipmentLoadingSummary.noofinstallment" 
									property="transhipmentLoadingSummary.noofinstallment"	class="input-group input-append date" validation="required" friendly-name="noofinstallment"   />
								</div>
							</div>

						</fieldset>
					</div>

					<!--     //<div class="form-group ">
        <label class="col-md-5 control-label">FROM DT</label>
        <div class="col-md-7 ">
         <div class="input-group input-append date" id="fromdateDate">
          <input type="text" class="form-control input-sm" name="fromdate" id="fromdate" ng-model="translo.fromdate" placeholder='dd/mm/yyyy' friendly-name="FROM DATE"
           validation="required" />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
      -->

					<div class="col-sm-10 col-md-5 col-lg-5">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label">FROM
									DT</label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="fromdateDate">
										<input type="text" class="form-control input-sm"
											name="fromdate" id="fromdate"
											ng-model="transhipmentLoadingSummary.fromdate"
											placeholder='dd/mm/yyyy' friendly-name="FROM DATE"
											validation="required" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-10 col-md-5 col-lg-5">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label">TO
									DT</label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="todateDate">
										<input type="text" class="form-control input-sm" name="todate"
											id="todate" ng-model="transhipmentLoadingSummary.todate"
											placeholder='dd/mm/yyyy' friendly-name="TO DATE"
											validation="required" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
					</div>

				</div>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<!-- <button class="btn btn-success" type="submit" id="submit"
								data-ng-click="submit()">
								<i class="fa fa-success"></i> Submit
							</button> -->
						 
								<button id="exportXl" type="button"
									class="btn btn-primary btn-m" data-ng-click="exportData()">Export
									To Text file</button>
							 
							<button class="btn btn-primary btn-m" type="button"
								id="discharge" data-ng-click="discharge()">Discharge
								list</button>
        
         
       <button class="btn btn-primary btn-m" type="button"
        id="discharge" data-ng-click="exportCSV()">Export CSV</button>
        
							<button class="btn btn-info" type="reset" id="reset"
								data-ng-click="resetAll()">
								<i class="fa fa-undo"></i> Reset
							</button>
       
       
       
       <a id="csvfileexport" stype="display:none" href="filePath/TranshipmentLoading.csv" download="TranshipmentLoading.csv"></a>
							<a id="tbDischargeExport" stype="display:none" href="filePath/Transhipmentdischargereport.txt" download="Transhipmentdischargereport.txt"></a>
							 <a id="tbPdfExport" stype="display:none" href="filePath/Transhipmentreport.txt" download="Transhipmentreport.txt"></a>
						</div>
					</div>
				</div>
			</form>
		</div>


	</div>
</div>