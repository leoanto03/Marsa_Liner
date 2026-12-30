
<div class="row book-widget-row">
	<div class="col-sm-12 col-md-12 col-lg-12">
		<div class="col-sm-4 col-md-4 col-lg-4">
			<fieldset>
				<!-- <div class="form-group">
        <label class="col-md-4 control-label">
         Service
        </label>
        <div class="col-md-8">
        <selectivity list="serviceList" property="reportHeader.serviceName" id="service"></selectivity>
        </div>
       </div> -->
				<div class="form-group">
					<label class="col-md-4 control-label"> Vessel </label>
					<div class="col-md-8">
						<selectivity list="vesselList" property="reportHeader.vessel"
							id="vessel"></selectivity>
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-4 control-label"> POL </label>
					<div class="col-md-8">
						<div class="col-md-4 nopadding">
							<selectivity list="polList" property="reportHeader.pol" id="pol"></selectivity>
						</div>
						<div class="col-md-8 nopadding">
							<label class="col-md-4 control-label"> POD </label>
							<div class="col-md-6 col-sm-push-2 nopadding">
								<selectivity list="podList" property="reportHeader.pod" id="pod"></selectivity>
							</div>
						</div>
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-4 control-label"> Customer </label>
					<div class="col-md-8">
						<selectivity list="customerList" property="reportHeader.customer"
							id="customer"></selectivity>
					</div>
				</div>
			</fieldset>
		</div>
		<div class="col-sm-4 col-md-4 col-lg-4">
			<fieldset>
				<div class="form-group">
					<label class="col-md-4 control-label"> Voyage </label>
					<div class="col-md-8">
						<selectivity list="voyageList" property="reportHeader.voyage"
							id="voyage"></selectivity>
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-4 control-label"> POLISO </label>
					<div class="col-md-8">
						<div class="col-md-4 nopadding">
							<selectivity list="isoList" property="reportHeader.polIso" id="polIso"></selectivity>
						</div>
						<div class="col-md-8 nopadding">
							<label class="col-md-4 control-label"> PODISO </label>
							<div class="col-md-6 col-sm-push-2 nopadding">
								<selectivity list="isoList" property="reportHeader.podIso" id="podIso"></selectivity>
							</div>
						</div>
					</div>
				</div>

				<div class="form-group">
					<label class="col-md-4 control-label"> Container No. </label>
					<div class="col-md-8">
						<input type="text" data-ng-model="reportHeader.containerNo"
							name="containerNo" id="containerNo"
							class="form-control input-sm ng-pristine ng-valid ng-touched"
							capitalize></input>
					</div>
				</div>

				<!-- <div class="form-group">
        <label class="col-md-4 control-label">
         POT
        </label>
        <div class="col-md-8">
         <div class="col-md-4 nopadding">
         <selectivity list="potList" property="reportHeader.pot" id="pot"></selectivity>
         </div> 
         <div class="col-md-8 nopadding">
         <label class="col-md-4 control-label">FPOD</label>
         <div class="col-md-6 col-sm-push-2 nopadding">
         <selectivity list="fpodList" property="reportHeader.fpod" id="fpod"></selectivity>
         </div>
         </div>
        </div>
       </div> -->
			</fieldset>
		</div>
		<div class="col-sm-4 col-md-4 col-lg-4">
			<fieldset>
				<div class="form-group">
					<label class="col-md-4 control-label"> Slot A/C </label>
					<div class="col-md-8">
						<selectivity list="slotList" property="reportHeader.slot"
							id="slot"></selectivity>
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-4 control-label"> FPOD </label>
					<div class="col-md-4">
						<selectivity list="fpodList" property="reportHeader.fpod"
							id="fpod"></selectivity>
					</div>
				</div>
				<div class="form-group">
					<label class="control-label col-md-4"> Date </label>
					<div class="col-md-8">
						<div class="input-group input-append date" id="report_date">
							<input type="text" class="form-control input-sm"
								placeholder="dd/mm/yyyy" ng-model="reportHeader.reportDate"
								name="reportDate" id="reportDate"> <span
								class="input-group-addon add-on"> <span
								class="glyphicon glyphicon-calendar"></span>
							</span>
						</div>

						<!-- 				<ng-bs3-datepicker -->
						<!-- 					data-ng-model="reportHeader.reportDate"  -->
						<!-- 					name="reportDate" id="rptDate"/> -->

					</div>
				</div>
			</fieldset>
		</div>
	</div>
</div>
<!-- <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
        <button class="btn  btn-success" ng-click="view()">
        View
       </button>
       <button class="btn btn-danger" type="reset" ng-click="cancel()">
        Reset
       </button>
      </div>
    
     </div>
    
    </div> -->
