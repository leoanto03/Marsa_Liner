<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<%@include file="/views/layout/panel-header-form.jsp"%>
				<input type="hidden" value="${form_code}" id="form_code_id">
				<div class="panel-body">

					<form class="form-horizontal" name="salesRptWithAvg">

						<div class="row book-widget-row">
							<br />

							<div class="col-sm-12 col-md-6 ol-lg-4">
								<fieldset>

									<div class="form-group form-group-label-left">
										<label class="col-md-3 col-md-offset-1 control-label ">Sector</label>
										<div class="col-md-7">
											<!-- <selectivity list="sectorList" property="salesRpt.sector"
												id="sector" ng-model="salesRpt.sector"> -->
												
												<select id="sector" multiple="multiple" name="sector" ng-model="salesRpt.lsector"
											 ng-options="option.id for option in sectorList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in sectorList" value="{{getOptionId(option)}}" 
											   data-ng-bind-template="{{option.sector}}"></option>
											</select>
											
										</div>
									</div>
									
									<div class="form-group">
									<label class="col-md-3 col-md-offset-1 control-label ">Slot A/c</label>
									<div class="col-md-7">
										<selectivity list="slotList"
											property="salesRpt.slot" name="slot"></selectivity>
									</div>
								</div>
								
								<div class="form-group">
									<label class="col-md-3 col-md-offset-1 control-label ">Sub Slot A/c</label>
									<div class="col-md-7">
										<selectivity list="subslotList"
											property="salesRpt.subslot" name="subslot"></selectivity>
									</div>
								</div>	

									<!-- <div class="form-group form-group-label-left">
        <label class="col-md-3 col-md-offset-1 control-label ">Vessel</label>
        <div class="col-md-7">
        <selectivity  list="vesselist" property="vessel" name="vessel"  id="vessel_code" object="salesRpt.vessel"> 
         <selectivity list="vesselist" property="vessel" name="vessel"
											object="salesRpt.vessel"></selectivity>

        </div>
       </div> -->

									<!-- <div class="form-group form-group-label-left" >
       <div class="row">
       <fieldset>
      
        <label class="col-md-4 control-label" >POL</label>
        <div class="col-md-2 padding-left-20" style="width:26.66% !important" class="selectivity-input example-input selectivity-slot voyage_sel" >
        <selectivity  list="voyagePortList" property="pol" object="salesRpt.pol" id="pol">
        <select ng-model="salesRpt.polList" multiple="multiple"
              							id="pol"  name="pol" ng-options="option for option in voyagePortList"
              						></select>
              						<select id="lpol" multiple="multiple" name="pol" ng-model="salesRpt.lpolList"
											 ng-options="option.id for option in polList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in polList" value="{{getOptionId(option)}}" 
											   data-ng-bind-template="{{option.lpol}}"></option>
											</select>
											
        </div>
       
       
      
        <label class="col-md-1 control-label">POD</label>
        <div class="col-md-2 " style="width:19.66% !important" class="selectivity-input example-input selectivity-slot voyage_sel" >
        <selectivity  list="voyagePortList" property="pod" object="salesRpt.pod" id="pod">										
        <select id="lpod" multiple="multiple" name="pol" ng-model="salesRpt.lpod"
											 ng-options="option.id for option in polList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in polList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.lpod}}"></option>
											</select>
        </div>
      
      
       </fieldset>
       </div>
       </div> 
       
       <div class="form-group form-group-label-left">
        <label class="col-md-3 col-md-offset-1 control-label ">Slot A/C</label>
        <div class="col-md-7">
         <div id="slot_select" class="selectivity-input example-input selectivity-slot slot_sel">
      	<selectivity list="slotList" property="salesRpt.slot" name="slot"></selectivity>
			</div>
        </div>
       </div>
       
      
       
       <div class="form-group form-group-label-left">
         
        <label class="col-md-3 col-md-offset-1 control-label ">Customer</label>
         <div class="col-md-7">
         <selectivity  list="customerList" property="salesRpt.customer" ng-model="salesRpt.customer" id="customer"></selectivity>
         </div> 
       </div> -->

								</fieldset>
							</div>


							<div class="col-sm-12 col-md-6 ol-lg-4">
								<fieldset>

									<div class="form-group form-group-label-left">
										<label class="col-md-3 col-md-offset-1 control-label ">Voyage</label>
										<div class="col-md-7">
											<!-- <div id="voyage_select"
												class="selectivity-input example-input selectivity-slot voyage_sel">
												<selectivity list="voyageList" property="voyage"
													object="salesRpt.voyage" id="voyage">
											</div> -->
											
											<select id="voyage" multiple="multiple" name="voyage" ng-model="salesRpt.lvoyage"
											 ng-options="option.id for option in voyageList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in voyageList" value="{{getOptionId(option)}}" 
											   data-ng-bind-template="{{option.voyage}}"></option>
											</select>
											
										</div>
									</div>
									
									<div class="form-group ">
								<label class="col-md-3 col-md-offset-1 control-label ">From Date</label>
								<div class="col-md-7 ">
									<div class="input-group input-append date" id="fromdateDate">
										<input type="text" class="form-control input-sm"
											name="fromdate" id="fromdate" ng-model="salesRpt.fromDate"
											placeholder='dd/mm/yyyy' friendly-name="FROM DATE"
											validation="required" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							
							<div class="form-group ">
								<label class="col-md-3 col-md-offset-1 control-label ">To Date</label>
								<div class="col-md-7 ">
									<div class="input-group input-append date" id="todateDate">
										<input type="text" class="form-control input-sm" name="todate"
											id="todate" ng-model="salesRpt.toDate"
											placeholder='dd/mm/yyyy' friendly-name="TO DATE"
											validation="required" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>

									<!-- <div class="form-group form-group-label-left">
										<label class="col-md-3 col-md-offset-1 control-label ">Hub</label>
										<div class="col-md-7">
											<div id="serviceHub_select"
												class="selectivity-input example-input selectivity-slot serviceHub_sel">
												<selectivity list="serivceHublist" property="salesRpt.serviceHub" 	id="serviceHub" ng-model="salesRpt.serviceHub">
											</div>
										</div>
									</div>
									
									<div class="form-group form-group-label-left">
										<label class="col-md-3 col-md-offset-1 control-label ">Flag</label>
										<div class="col-md-7">
											<div id="serviceHub_select"
												class="selectivity-input example-input selectivity-slot serviceHub_sel">
												<selectivity list="mktgFlaglist" property="salesRpt.mktgflag" 	id="mktgflag" ng-model="salesRpt.mktgflag">
											</div>
										</div>
									</div>
																		

									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-3 col-md-offset-1">From
											Date </label>
										<div class="col-md-7">
											<div class="input-group input-append date" id="tb_fromDate">
												<input type="text" class="form-control input-sm"
													placeholder="dd/mm/yyyy" ng-model="salesRpt.fromDate"
													name="fromDate" id="fromDate"> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>
										</div>
									</div>

									<div class="form-group">
             							<label for="inputPassword" class="control-label col-md-3 col-md-offset-1">To Date
             							</label>
            								<div class="col-md-7">
             									<div class="input-group input-append date" id="tb_toDate">
                									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
                									ng-model="salesRpt.toDate" name="toDate" id="toDate">
		           									 <span class="input-group-addon add-on">
                        								<span class="glyphicon glyphicon-calendar"></span>
                    								 </span>
        									     </div>
            								</div>
           							</div> -->




								</fieldset>
							</div>

						</div>

						<div class="form-actions">
							<div class="row">
								<div class="col-md-12 ">
									<button class="btn btn-primary"
										ng-click="newExportExcel(salesRpt)">
										<i class="fa fa-download"> </i>Export to Excel
									</button>
									<a id="excelExport" style="display: none" ng-href={{salesRpt.filePath}} download={{salesRpt.fileName}}></a>
									<button class="btn btn-info" type="reset"
										class="btn btn-success" ng-click="formreset()">
										<i class="fa fa-undo"> </i>Reset
									</button>
								</div>
							</div>
						</div>
					</form>

				</div>
				<!-- /panel-body -->
			</div>
			<!-- /panel-default -->
		</div>
	</div>
</div>