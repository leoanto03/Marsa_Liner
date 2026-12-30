<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
	
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%--  <%@include file="/views/layout/panel-header.jsp"%>
   <input type="hidden" value="${form_code}" id="form_code_id" /> --%>
		<div class="panel panel-default">
			<%-- <div class="panel-body">
				<div class="row book-widget-row">

					<div class="col-sm-12">
						<fieldset>
							<div class="col-md-4">
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-3 bold">Agent
										:</label>
									<div class="col-md-8">
										{{mdaAccounting.supplierName}}</div>
								</div>
							</div>

							<div class="col-md-3">
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-5 bold">Month
										:</label>
									<div class="col-md-7">
										{{mdaAccounting.monthOfYear}}</div>
								</div>
							</div>
							
							<div class="col-md-2">
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-7 bold">Currency
										:</label>
									<div class="col-md-5">
										{{currency}}</div>
								</div>
							</div>
                            <div class="col-md-3">
                             <div class="form-group">
                              <label for="inputPassword" class="control-label col-md-5 bold">Company
                               :</label>
                              <div class="col-md-7">
                               {{companyName}}</div>
                             </div>
                            </div>
                            
                            
                             <div class="col-md-12">
                             <div class="form-group"><br><br>
                            <!--  <label for="inputPassword" class="control-label col-md-5 bold">Opening Balance    
                               :  </label> -->
                               <br> <br> <label for="inputPassword"
										class="control-label col-md-5 bold" ng-if="remittancesOpenBal >0 && mdaAccounting.bcAmountOpenBal >0">Opening Balance : Due to Agent</label> 
										<label for="inputPassword"
										class="control-label col-md-5 bold" ng-if="remittancesOpenBal <0 && mdaAccounting.bcAmountOpenBal <0">Opening Balance : Due to Marsa Ocean</label>
                             <table class="table table-striped table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										<th>Exchange Rate</td>
										<th>TC Amount</td>
										<th>BC Amount</td>
									</tr>
									<tbody class="dataTables-Main-Body">
									

										
										
										
										
										
										
										<tr>
											<td>{{exchangeRate}}</td>
											<td>{{remittancesOpenBal | number:2}}</td>
											<td>{{remittancesOpenBalbc | number:2}}</td>

										</tr>
										
										<!-- <tr ng-if="mdaAccounting.month==5">
										
											<td><input type="text" class="form-control input-sm" ng-model="mdaAccounting.exchangeRate" 
											
											ng-blur="calculateExchageRateHdr(mdaAccounting.exchangeRate)"
											ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" validation="required"
											name="exchangeRate" ></td>
											
											<td><input type="text" class="form-control input-sm" ng-model="mdaAccounting.tcAmountOpenBal" 
											ng-keyup="tcToBcHdrAmtCalculation(mdaAccounting.tcAmountOpenBal)"  
										   validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
											
											name="tcAmountOpenBal" ></td>
											
											<td><input type="text" class="form-control input-sm" ng-model="mdaAccounting.bcAmountOpenBal" 
											
											ng-keyup="bcToTcHdrAmtCalculation(mdaAccounting.bcAmountOpenBal)"
										    validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
											name="bcAmountOpenBal" ></td>
											
											
										</tr> -->
										
										
										
										
								
										
										
									</tbody>
								</thead>	
							</table>	
                              
                              <!-- <div class="col-md-7">
                               {{mdaAccounting.remittancesOpenBal}}</div> -->
                             </div>
                            </div>

						</fieldset>
					</div>
				</div>

			</div> --%>
			
			<div class="table-responsive " id="daDiv">
			<br>
			<br>
			<div class="col-md-4">
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-3 bold">Agent
										:</label>
									<div class="col-md-8">
										{{mdaAccounting.supplierName}}</div>
								</div>
							</div>
							
							<div class="col-md-3">
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-5 bold">Month
										:</label>
									<div class="col-md-7">
										{{mdaAccounting.monthOfYear}}</div>
								</div>
							</div>
							
							<div class="col-md-2">
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-7 bold">Currency
										:</label>
									<div class="col-md-5">
										{{currency}}</div>
								</div>
							</div>
							
							<div class="col-md-3">
                             <div class="form-group">
                              <label for="inputPassword" class="control-label col-md-5 bold">Company
                               :</label>
                              <div class="col-md-7">
                               {{mdaAccounting.companyName}}</div>
                             </div>
                            </div>
                            <br>
                            <div class="form-group">
									<br>
									<br>
									
									<br> <br> 
									<label for="inputPassword"
										class="control-label col-md-5 bold" ng-if="mdaAccounting.bcAmountOpenBal >0">Opening Balance : Due to Agent</label> 
										<label for="inputPassword"
										class="control-label col-md-5 bold" ng-if="mdaAccounting.bcAmountOpenBal <0">Opening Balance : Due to Marsa Ocean</label>
										</div>
							
					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th>Exchange Rate</th>
								<th>TC Amount</th>
								<th>BC Amount</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
								<td>{{mdaAccounting.exchangeRate}}</td>
								<td>{{mdaAccounting.tcAmountOpenBal | number:3}}</td>
								<td>{{mdaAccounting.bcAmountOpenBal | number:3}}</td>
								
							</tr>
						</tbody>
					</table>
				</div>
			<br>
			
			<div class="panel-heading bold toggleBlock-currsor" ng-click="toggleBlock('daDiv')"> DA ACCOUNTING</div>
				<div class="table-responsive " id="daDiv">
					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="sorting width_20" st-sort="voyageNo">Voyage</th>
								<th class="sorting width_15" st-sort="portCode">Port</th>
								<th class="sorting width_20" st-sort="sailedDate">Sailing
									Date</th>
								<th class="sorting width_15" st-sort="amountLocal">TC
									Amount</th>
								<th class="sorting width_15" st-sort="amountUsd">BC Amount</th>
								<%-- <security:authorize access="hasRole('${form_code}_${approve}')">
								<th class="width_7">Action</th>
								</security:authorize> --%>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="ObjList in mdaAccounting.lMdaMonthlyList">
								<td class="sorting ">{{ObjList.voyageNo}}</td>
								<td>{{ObjList.portCode}}</td>
								<td class="sorting ">{{ObjList.sailedDate}}</td>
								<td class="sorting ">{{ObjList.tcAmount| number:3}}</td>
								<td class="sorting ">{{ObjList.bcAmount| number:3}}</td>
								
								
<!-- 								<span ng-if="ObjList.status=='Pending'"> -->
									<security:authorize access="hasRole('${form_code}_${approve}')">
								<!-- <td class=" td-actions text-center" ><span ng-if="ObjList.status=='Pending'"> <i
										class="fa fa-share" title="Approve"
										data-ng-click="viewDisProvision(ObjList)"></i>
								</span>                            
                           		</td> -->
                           		
                           		</security:authorize>
                           		
                           		
                           		
							</tr>
						</tbody>
					</table>
				</div>
				<br>
				<!-- <div class="row">
						<div class="col-md-12">
						<div class="col-sm-12 col-md-4 ol-lg-4"></div>
						<div class="col-sm-12 col-md-4 ol-lg-4">
								<fieldset>

									<div class="form-group form-group-label-left">

										<label class="col-md-5 col-md-offset-1 control-label" >Total</label>
										<div class="col-md-4"> 
											<input type="text" class="form-control input-sm text-right" style="margin-left:142px"
											 ng-model="mdaAccounting.daTotalTcAmount	" disabled
											name="closingTcAmount">
										</div>
									</div>

								</fieldset>
							</div>

							<div class="col-sm-12 col-md-4 ol-lg-4">
								<fieldset>

									<div class="form-group form-group-label-left">

										<label class="col-md- col-md-offset-1 control-label "></label>
										<div class="col-md-4">
											<input type="text" class="form-control input-sm text-right"  style="margin-left:140px"
											ng-model="mdaAccounting.daTotalBcAmount"  disabled
											name="closingTcAmount" >
										</div>
										
									</div>

								</fieldset>
							</div>
						</div>
				</div> -->
				<div class="col-md-12">
						<div class="col-md-1" style="margin-left: 662px;">
							<label>Total</label>
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 107px"
									ng-model="mdaAccounting.daTotalTcAmount| number:3" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 107px;margin-left: 105px;"
									ng-model="mdaAccounting.daTotalBcAmount| number:3" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
					<br>
				<br>
			
			<div class="panel-heading bold toggleBlock-currsor" ng-click="toggleBlock('othercostdiv')"> OTHER COST ITEM</div>
			
				<div class="table-responsive " id="othercostdiv">
					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th colspan=1 class="width_1"></th>
								<th class="sorting width_20" >Description</th>
								<th class="sorting width_10" >Claim No.</th>
								<th class="sorting width_10">level 1 Approver</th>
								<th class="sorting width_10">level 1 Remarks</th>
							    <!-- <th class="sorting width_10">level 2 Approver</th> -->
							    <th class="sorting width_10">level 2 Remarks</th> 
							    <th ng-if="mdaAccounting.userAgent == 'False'" class="sorting width_10">Cost to</th>
							    <th class="sorting width_10" >Voyage</th>
						        <th class="sorting width_5" >Ex-Rate</th>
								<th class="sorting width_7" >TC Amount</th>
								<th class="sorting width_7" >BC Amount</th>
							</tr>
						</thead>
						
						<tbody ng-repeat="(trIndex, row) in mdaAccounting.lOtherCostList">
							<tr>
								<td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select"><i></i></label></td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.otherdescription" 
										name="otherdescription" disabled>
								</td>
									
								
							<td class="sorting "> <a ng-click="viewClaim(row.agentId)" class="tool-tip-span font-blue"> {{row.agentNewId}}</a></td>
								
									 <td class="sorting ">
								<input type="text" class="form-control input-sm" ng-model="row.approverOne"  disabled
										name="approverOne" > 	
										
										<td class="sorting ">{{row.oneCmt}}</td>
										
											<!-- <td class="sorting ">
								<input type="text" class="form-control input-sm" ng-model="row.approverTwo"  disabled
										name="approverTwo" >  -->
										
										<td class="sorting ">{{row.twoCmt}}</td>							
								
								<!-- </td>  -->
							<td ng-if="mdaAccounting.userAgent == 'False'" class="sorting ">
								<input type="text" class="form-control input-sm" ng-model="row.costTo"  disabled
										name="costTo" > 
										</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.voyage"  disabled
										name="voyage" >
								</td>
								
								
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.exchangeRate" 
											name="otherExchangeRate" placeholder="0.0" ng-blur="otherExRateCalc(row);" disabled>
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.otherTCAmount| number:3" 
											name="otherTCAmount" placeholder="0.0" ng-blur="otherTCCalc(row);" disabled>
								</td>
								<td class="sorting "> 
									<input type="text" class="form-control input-sm" ng-model="row.otherBCAmount| number:3" 
											name="otherBCAmount" placeholder="0.0" ng-blur="otherBCCalc(row);" disabled>
								</td>
							</tr>
						</tbody>
						
					</table>
<!-- 					<div class="padding-right-5" ng-if="mdaAccounting.companyCode !='C0001'"> -->
<!-- 			      		<div class="col-md-4"> -->
<!-- 			          		  <button ng-click="addOtherCostRow(mdaAccounting.lOtherCostList)" class="btn btn-sm btn-info" tooltip="Add Row" type="button"> -->
<!-- 					            <i class="fa fa-plus"></i> -->
<!-- 					           </button> -->
<!-- 					           <button ng-click="removeOtherCostRow(mdaAccounting.lOtherCostList)" class="btn btn-sm btn-danger" type="button" tooltip="Delete"> -->
<!-- 					            <i class="fa  fa-trash-o"></i> -->
<!-- 					           </button> -->
<!-- 			          	</div> -->
<!-- 			        </div> -->
				</div>
				
				<br>
				
				<!-- <div class="row">
						<div class="col-md-12">
						<div class="col-sm-12 col-md-4 ol-lg-4"></div>
						<div class="col-sm-12 col-md-4 ol-lg-4">
								<fieldset>

									<div class="form-group form-group-label-left">

										<label class="col-md-5 col-md-offset-1 control-label ">Total</label>
										<div class="col-md-4"> 
											<input type="text" class="form-control input-sm" style="margin-left:203px"
											 ng-model="mdaAccounting.otherCostTotalTcAmount" disabled
											name="closingTcAmount">
										</div>
									</div>

								</fieldset>
							</div>

							<div class="col-sm-12 col-md-4 ol-lg-4">
								<fieldset>

									<div class="form-group form-group-label-left">

										<label class="col-md- col-md-offset-1 control-label "></label>
										<div class="col-md-4">
											<input type="text" class="form-control input-sm"  style="margin-left:207px"
											ng-model="mdaAccounting.otherCostTotalBcAmount"  disabled
											name="closingTcAmount" >
										</div>
										
									</div>

								</fieldset>
							</div>
						</div>
				</div> -->
				
				<div class="col-md-12">
						<div class="col-md-1" style="margin-left: 849px;">
							<label>Total</label>
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 100px; margin-left: 67px;"
									ng-model="mdaAccounting.otherCostTotalTcAmount| number:3" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px; margin-left: 69px;"
									ng-model="mdaAccounting.otherCostTotalBcAmount| number:3" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
				<br>
				
				<br>
				
			
			<div class="panel-heading bold toggleBlock-currsor" ng-click="toggleBlock('remittanancePaid')"> REMITTANCES PAID</div>
			
				<div class="table-responsive " id="remittanancePaid" >
					<table class="table table-striped b-t b-light toggleBlock-currsor"  >
						<thead class="dataTables-Main-Head">
							<tr>
								<th colspan=1 class="width_1"></th>
								<th class="sorting width_20" st-sort="sailedDate">Description</th>
								<th class="sorting width_10" >Ex-Rate</th>
								<th class="sorting width_15" st-sort="amountLocal">TC Amount</th>
								<th class="sorting width_15" st-sort="amountUsd">BC Amount</th>
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex, row) in mdaAccounting.lRemittancePaidList" >
							<!-- <tr ng-if="mdaAccounting.supplierName == 'MARSALINER SHIPPING (M) SDN BHD' || mdaAccounting.supplierName == 'MARSALINER SHIPPING PTE LTD'
			      		|| mdaAccounting.supplierName == 'QINGDAO BURNASIA INTERNATIONAL LOGISTICS CO LTD' || mdaAccounting.supplierName == 'KUKBO EXPRESS CO., LTD.' || 
			      		mdaAccounting.supplierName == 'LOGISTIC MARITIME  SERVICES' || mdaAccounting.supplierName == 'MBK LOGISTICS -MUN (AS AGENTS OF SIMA MARINE)' || 
			      		mdaAccounting.supplierName == 'MBK LOGISTICS -COK (AS AGENTS OF SIMA MARINE)' || mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD' || 
			      		mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD - VIZ' || mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD - CHN' ">
								<td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select"><i></i></label></td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.remitPaiddescription" 
										name="remitPaiddescription" >
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.exchangeRate" 
											name="remitPaidExchangeRate" placeholder="0.0" ng-blur="remitPaidExRateCalc(row);">
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.remitPaidTCAmount" 
											name="remitPaidTCAmount" placeholder="0.0" ng-blur="remitPaidTCCalc(row);"
											ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" 
											oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); this.value = this.value.replace(/(\..*)\./g, '$1');">
								</td>
								<td class="sorting "> 
									<input type="text" class="form-control input-sm" ng-model="row.remitPaidBCAmount" 
											name="remitPaidBCAmount" placeholder="0.0" ng-blur="remitPaidBCCalc(row);"
											ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" 
											oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); this.value = this.value.replace(/(\..*)\./g, '$1');">
								</td>
							</tr> -->
							
							<tr >
								<td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select"><i></i></label></td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.remitPaiddescription" readonly
										name="remitPaiddescription" >
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.exchangeRate" readonly
											name="remitPaidExchangeRate" placeholder="0.0" ng-blur="remitPaidExRateCalc(row);">
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.remitPaidTCAmount| number:3" readonly
											name="remitPaidTCAmount" placeholder="0.0"
											ng-blur="remitPaidTCCalc(row);">
								</td>
								<td class="sorting "> 
									<input type="text" class="form-control input-sm" ng-model="row.remitPaidBCAmount| number:3" readonly
											name="remitPaidBCAmount" placeholder="0.0"
											ng-blur="remitPaidBCCalc(row);" >
								</td>
							</tr>
						</tbody>
					</table>
					<div class="padding-right-5">
			      		<!-- <div class="col-md-4" ng-if="mdaAccounting.supplierName == 'MARSALINER SHIPPING (M) SDN BHD' || mdaAccounting.supplierName == 'MARSALINER SHIPPING PTE LTD'
			      		|| mdaAccounting.supplierName == 'QINGDAO BURNASIA INTERNATIONAL LOGISTICS CO LTD' || mdaAccounting.supplierName == 'KUKBO EXPRESS CO., LTD.' || 
			      		mdaAccounting.supplierName == 'LOGISTIC MARITIME  SERVICES' || mdaAccounting.supplierName == 'MBK LOGISTICS -MUN (AS AGENTS OF SIMA MARINE)' || 
			      		mdaAccounting.supplierName == 'MBK LOGISTICS -COK (AS AGENTS OF SIMA MARINE)' || mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD' || 
			      		mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD - VIZ' || mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD - CHN' ">
			          		  <button ng-click="addRemittancePaidRow(mdaAccounting.lRemittancePaidList)" class="btn btn-sm btn-info" tooltip="Add Row" type="button">
					            <i class="fa fa-plus"></i>
					           </button>
					           <button ng-click="removeRemittancePaidRow(mdaAccounting.lRemittancePaidList)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
					            <i class="fa  fa-trash-o"></i>
					           </button>
			          	</div> -->
			        </div>
				</div>
				
				
				<br>
				<!-- <div class="row">
						<div class="col-md-12">
						<div class="col-sm-12 col-md-4 ol-lg-4"></div>
						<div class="col-sm-12 col-md-4 ol-lg-4">
								<fieldset>

									<div class="form-group form-group-label-left">

										<label class="col-md-5 col-md-offset-1 control-label ">Total</label>
										<div class="col-md-4"> 
											<input type="text" class="form-control input-sm" style="margin-left:203px"
											 ng-model="mdaAccounting.remittancePaidTotalTcAmount" disabled
											name="closingTcAmount">
										</div>
									</div>

								</fieldset>
							</div>

							<div class="col-sm-12 col-md-4 ol-lg-4">
								<fieldset>

									<div class="form-group form-group-label-left">

										<label class="col-md- col-md-offset-1 control-label "></label>
										<div class="col-md-4">
											<input type="text" class="form-control input-sm"  style="margin-left:207px"
											ng-model="mdaAccounting.remittancePaidTotalBcAmount"  disabled
											name="closingTcAmount" >
										</div>
										
									</div>

								</fieldset>
							</div>
						</div>
				</div> -->
				
				<div class="col-md-12">
						<div class="col-md-1" style="margin-left: 535px;">
							<label>Total</label>
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 107px;"
									ng-model="mdaAccounting.remittancePaidTotalTcAmount| number:3" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 107px;margin-left: 200px;"
									ng-model="mdaAccounting.remittancePaidTotalBcAmount| number:3" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
				<br>
				<br>
				
				<br>
				
			</div>
			
			<div class="panel-heading bold toggleBlock-currsor" ng-click="toggleBlock('freightCostdiv')"> FREIGHT COLLECTION MADE</div>
				<div class="table-responsive ">
					<table class="table table-striped table-hover dataTable no-footer" id="freightCostdiv">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="sorting width_35" st-sort="sailedDate">Description</th>
								<th class="sorting width_15" st-sort="amountLocal">TC Amount</th>
								<th class="sorting width_10" st-sort="amountUsd">BC Amount</th>
								<th class="sorting width_5" st-sort="amountUsd">Action</th>
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex, row) in mdaAccounting.lAgentsCollectionMade" >
							<tr>
								<td class="sorting ">{{row.agentCollectionDescrption}} &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; [<span style="font-size:12px;">Voucher Date From {{row.wkStartVoucherDate}} to {{row.wkEndVoucherDate}}</span>]</td>
								<td class="sorting ">{{row.agentTCCollectionAmount| number:3}}</td>
								<td class="sorting ">{{row.agentBCCollectionAmount| number:3}}</td>
								<td class="sorting "><div class="col-xs-3 pull-left">
												<label class="line-height-30 cursor-pointer"
													data-ng-click="showSplitPopup(row)">
													<i class="fa fa-expand"></i>
												</label>
											</div></td>
							</tr>
						</tbody>
						
					</table>
				</div>
				<br>
				<!-- <div class="row">
						<div class="col-md-12">
						<div class="col-sm-12 col-md-4 ol-lg-4"></div>
						<div class="col-sm-12 col-md-4 ol-lg-4">
								<fieldset>

									<div class="form-group form-group-label-left">

										<label class="col-md-5 col-md-offset-1 control-label ">Total</label>
										<div class="col-md-4"> 
											<input type="text" class="form-control input-sm" style="margin-left:203px"
											 ng-model="mdaAccounting.freightModeTotalTcAmount" disabled
											name="closingTcAmount">
										</div>
									</div>

								</fieldset>
							</div>

							<div class="col-sm-12 col-md-4 ol-lg-4">
								<fieldset>

									<div class="form-group form-group-label-left">

										<label class="col-md- col-md-offset-1 control-label "></label>
										<div class="col-md-4">
											<input type="text" class="form-control input-sm"  style="margin-left:207px"
											ng-model="mdaAccounting.freightModeTotalBcAmount"  disabled
											name="closingTcAmount" >
										</div>
										
									</div>

								</fieldset>
							</div>
						</div>
				</div> -->
				
				<div class="col-md-12">
						<div class="col-md-1" style="margin-left: 537px;">
							<label>Total</label>
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 100px;"
									ng-model="mdaAccounting.freightModeTotalTcAmount| number:3" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 100px;margin-left: 175px;"
									ng-model="mdaAccounting.freightModeTotalBcAmount| number:3" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
				<br>
				<br>
				
			
			<div class="panel-heading bold toggleBlock-currsor" ng-click="toggleBlock('remittananceReceived')"> REMITTANCES RECEIVED</div>
			
				<div class="table-responsive " id="remittananceReceived">
					<table class="table table-striped table-hover dataTable no-footer" >
						<thead class="dataTables-Main-Head">
							<tr>
								<th colspan=1 class="width_1"></th>
								<th class="sorting width_20" st-sort="sailedDate">Description</th>
								<th class="sorting width_10" >Ex-Rate</th>
								<th class="sorting width_15" st-sort="amountLocal">TC Amount</th>
								<th class="sorting width_15" st-sort="amountUsd">BC Amount</th>
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex, row) in mdaAccounting.lRemittanceReceivedList" >
							<!-- <tr ng-if="mdaAccounting.supplierName == 'MARSALINER SHIPPING (M) SDN BHD' || mdaAccounting.supplierName == 'MARSALINER SHIPPING PTE LTD'
			      		|| mdaAccounting.supplierName == 'QINGDAO BURNASIA INTERNATIONAL LOGISTICS CO LTD' || mdaAccounting.supplierName == 'KUKBO EXPRESS CO., LTD.' || 
			      		mdaAccounting.supplierName == 'LOGISTIC MARITIME  SERVICES' || mdaAccounting.supplierName == 'MBK LOGISTICS -MUN (AS AGENTS OF SIMA MARINE)' || 
			      		mdaAccounting.supplierName == 'MBK LOGISTICS -COK (AS AGENTS OF SIMA MARINE)' || mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD' || 
			      		mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD - VIZ' || mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD - CHN' ">
								<td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select"><i></i></label></td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.remitReceiveddescription" 
										name="remitReceiveddescription" >
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.exchangeRate" 
											name="remitReceivedExchangeRate" placeholder="0.0" ng-blur="remitRecExRateCalc(row);">
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.remitReceivedTCAmount" 
											name="remitReceivedTCAmount" placeholder="0.0"  ng-blur="remitRecTCCalc(row);"
											ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" 
											oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); this.value = this.value.replace(/(\..*)\./g, '$1');">
								</td>
								<td class="sorting "> 
									<input type="text" class="form-control input-sm" ng-model="row.remitReceivedBCAmount" 
											name="remitReceivedBCAmount" placeholder="0.0" ng-blur="remitRecBCCalc(row);"
											ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" 
											oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); this.value = this.value.replace(/(\..*)\./g, '$1');">
								</td>
							</tr> -->
							
							<tr>
								<td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select"><i></i></label></td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.remitReceiveddescription" readonly
										name="remitReceiveddescription" >
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.exchangeRate" readonly
											name="remitReceivedExchangeRate" placeholder="0.0" ng-blur="remitRecExRateCalc(row);">
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.remitReceivedTCAmount| number:3" readonly
											name="remitReceivedTCAmount" placeholder="0.0"  ng-blur="remitRecTCCalc(row);">
								</td>
								<td class="sorting "> 
									<input type="text" class="form-control input-sm" ng-model="row.remitReceivedBCAmount| number:3" readonly
											name="remitReceivedBCAmount" placeholder="0.0" ng-blur="remitRecBCCalc(row);">
								</td>
							</tr>
						</tbody>
					</table>
					<div class="padding-right-5">
			      		<!-- <div class="col-md-4" ng-if="mdaAccounting.supplierName == 'MARSALINER SHIPPING (M) SDN BHD' || mdaAccounting.supplierName == 'MARSALINER SHIPPING PTE LTD'
			      		|| mdaAccounting.supplierName == 'QINGDAO BURNASIA INTERNATIONAL LOGISTICS CO LTD' || mdaAccounting.supplierName == 'KUKBO EXPRESS CO., LTD.' || 
			      		mdaAccounting.supplierName == 'LOGISTIC MARITIME  SERVICES' || mdaAccounting.supplierName == 'MBK LOGISTICS -MUN (AS AGENTS OF SIMA MARINE)' || 
			      		mdaAccounting.supplierName == 'MBK LOGISTICS -COK (AS AGENTS OF SIMA MARINE)' || mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD' || 
			      		mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD - VIZ' || mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD - CHN' ">
			          		  <button ng-click="addRemittanceReceivedRow(mdaAccounting.lRemittanceReceivedList)" class="btn btn-sm btn-info" tooltip="Add Row" type="button">
					            <i class="fa fa-plus"></i>
					           </button>
					           <button ng-click="removeRemittanceReceivedRow(mdaAccounting.lRemittanceReceivedList)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
					            <i class="fa  fa-trash-o"></i>
					           </button>
			          	</div> -->
			        </div>
				</div>
				<br>
				<!-- <div class="row" >
						<div class="col-md-12">
						<div class="col-sm-12 col-md-4 ol-lg-4"></div>
						<div class="col-sm-12 col-md-4 ol-lg-4">
								<fieldset>

									<div class="form-group form-group-label-left">

										<label class="col-md-5 col-md-offset-1 control-label ">Total</label>
										<div class="col-md-4"> 
											<input type="text" class="form-control input-sm" style="margin-left:203px"
											 ng-model="mdaAccounting.remittanceReciTotalTcAmount" disabled
											name="closingTcAmount">
										</div>
									</div>

								</fieldset>
							</div>

							<div class="col-sm-12 col-md-4 ol-lg-4">
								<fieldset>

									<div class="form-group form-group-label-left">

										<label class="col-md- col-md-offset-1 control-label "></label>
										<div class="col-md-4">
											<input type="text" class="form-control input-sm"  style="margin-left:207px"
											ng-model="mdaAccounting.remittanceReciTotalBcAmount"  disabled
											name="closingTcAmount" >
										</div>
										
									</div>

								</fieldset>
							</div>
						</div>
				</div> -->
				
				<div class="col-md-12">
						<div class="col-md-1" style="margin-left: 537px;">
							<label>Total</label>
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 100px;"
									ng-model="mdaAccounting.remittanceReciTotalTcAmount| number:3" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 100px;margin-left: 175px;"
									ng-model="mdaAccounting.remittanceReciTotalBcAmount| number:3" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
				
				<br>
				
				<br>
				
			
			
			
			<div class="panel-heading bold toggleBlock-currsor" ng-click="toggleBlock('otherCredits')"> OTHER CREDITS</div>
				<div class="table-responsive " id="otherCredits">
					<table class="table table-striped table-hover dataTable no-footer" >
						<thead class="dataTables-Main-Head">
							<tr>
								<th colspan=1 class="width_1"></th>
								<th class="sorting width_20">Description</th>
								<th class="sorting width_10" >Ex-Rate</th>
								<th class="sorting width_15">TC Amount</th>
								<th class="sorting width_15">BC Amount</th>
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex, row) in mdaAccounting.lOtherCreditlist" >
							<tr>
								<td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select" ng-disabled="row.daReject == false"><i></i></label></td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.otherCreditsDescrption" 
										name="otherCreditsdescription" ng-disabled="row.daReject == false">
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.exchangeRate" 
											name="otherCreditsExchangeRate" placeholder="0.0" ng-blur="ocExRateCalc(row);"
											ng-disabled="row.daReject == false">
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.otherCreditsTCAmount" 
											name="otherCreditsTCAmount" placeholder="0.0" ng-blur="ocTCCalc(row);"
											ng-disabled="row.daReject == false"
											ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" 
											oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); this.value = this.value.replace(/(\..*)\./g, '$1');">
								</td>
								<td class="sorting "> 
									<input type="text" class="form-control input-sm" ng-model="row.otherCreditsBCAmount" 
											name="otherCreditsBCAmount" placeholder="0.0"  ng-blur="ocBCCalc(row);"
											ng-disabled="row.daReject == false"
											ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" 
											oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); this.value = this.value.replace(/(\..*)\./g, '$1');">
								</td>
							</tr>
						</tbody>
						
					</table>
					<div class="padding-right-5">
			      		<!-- <div class="col-md-4">
			          		  <button ng-click="addOtherCreditsRow(mdaAccounting.lOtherCreditlist)" class="btn btn-sm btn-info" tooltip="Add Row" type="button">
					            <i class="fa fa-plus"></i>
					           </button>
					           <button ng-click="removeOtherCreditsRow(mdaAccounting.lOtherCreditlist)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
					            <i class="fa  fa-trash-o"></i>
					           </button>
			          	</div> -->
			        </div>
				</div>
				<br>
				<!-- <div class="row">
						<div class="col-md-12">
						<div class="col-sm-12 col-md-4 ol-lg-4"></div>
						<div class="col-sm-12 col-md-4 ol-lg-4">
								<fieldset>

									<div class="form-group form-group-label-left">

										<label class="col-md-5 col-md-offset-1 control-label ">Total</label>
										<div class="col-md-4"> 
											<input type="text" class="form-control input-sm" style="margin-left:203px"
											 ng-model="mdaAccounting.otherCreditTotalTcAmount" disabled
											name="closingTcAmount">
										</div>
									</div>

								</fieldset>
							</div>

							<div class="col-sm-12 col-md-4 ol-lg-4">
								<fieldset>

									<div class="form-group form-group-label-left">

										<label class="col-md- col-md-offset-1 control-label "></label>
										<div class="col-md-4">
											<input type="text" class="form-control input-sm"  style="margin-left:207px"
											ng-model="mdaAccounting.otherCreditTotalBcAmount"  disabled
											name="closingTcAmount" >
										</div>
										
									</div>

								</fieldset>
							</div>
						</div>
				</div> -->
				
				<div class="col-md-12">
						<div class="col-md-1" style="margin-left: 537px;">
							<label>Total</label>
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm"
									style="width: 100px;"
									ng-model="mdaAccounting.otherCreditTotalTcAmount| number:3" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm"
									style="width: 100px;margin-left: 200px;"
									ng-model="mdaAccounting.otherCreditTotalBcAmount| number:3" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
				
				
			
			
				<br><br><br>
				
				
				<%-- <div class="row">
						<div class="col-md-12">
						<div class="col-sm-12 col-md-4 ol-lg-4">
					<label for="inputPassword"
					class="control-label col-md-5 bold" ng-if="mdaAccounting.closingTcAmount >0 && mdaAccounting.closingBcAmount >0">Due to Agent</label> 
					<label for="inputPassword"
					class="control-label col-md-5 bold" ng-if="mdaAccounting.closingTcAmount <0 && mdaAccounting.closingBcAmount <0">Due to Marsa Ocean</label>
				</div>
						
						<div class="col-sm-12 col-md-4 ol-lg-4">
								<fieldset>

									<div class="form-group form-group-label-left">

										<label class="col-md-5 col-md-offset-1 control-label ">Closing Tc Amount</label>
										<div class="col-md-5"> 
											<input type="text" class="form-control input-sm" ng-model="mdaAccounting.closingTcAmount" disabled
											name="closingTcAmount">
										</div>
									</div>

								</fieldset>
							</div>

							<div class="col-sm-12 col-md-4 ol-lg-4">
								<fieldset>

									<div class="form-group form-group-label-left">

										<label class="col-md-5 col-md-offset-1 control-label ">Closing Bc Amount</label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm" ng-model="mdaAccounting.closingBcAmount"  disabled
											name="closingTcAmount" >
										</div>
										
									</div>

								</fieldset>
							</div>
						
						
						
						</div>
				</div> --%>
				
				<div class="col-md-12">
						<div class="col-md-4" >
							<label for="inputPassword" class="bold"
							ng-if="mdaAccounting.closingTcAmount >0 && mdaAccounting.closingBcAmount >0">Due
							to Agent</label> <label for="inputPassword"
							class="bold"
							ng-if="mdaAccounting.closingTcAmount <0 && mdaAccounting.closingBcAmount <0">Due
							to Marsa Ocean</label>
							</div>
							<div class="col-md-2" >
								<label style="margin-left: 64px;">Closing Tc Amount</label>
								
							</div>
							<div class="col-md-2" >
								
								<div >
									<input type="text" class="form-control input-sm" style="width: 120px;margin-left: 22px;"
										ng-model="mdaAccounting.closingTcAmount| number:3" disabled
										name="closingTcAmount">
								</div>
							</div>
							<div class="col-md-2" >
								<label style="margin-left: -11px;">Closing Bc Amount</label>
								
							</div>
							<div class="col-md-2" >
								
								<div >
									<input type="text" class="form-control input-sm" style="width: 120px;margin-left: -72px;"
										ng-model="mdaAccounting.closingBcAmount| number:3" disabled
										name="closingTcAmount">
								</div>
							</div>
					</div>
					
					<br>
					<br>
			
			<div class="form-actions">
					<div class="row">
						<div class="col-md-12">

<!-- 							<span>
								<button class="btn btn-success " type="button" ng-click="saveMda()">
									<i class="fa fa-save"></i>&nbsp; Save
								</button>
							</span>
							 -->
							 
							<span ng-if="mdaAccounting.userAgent =='True' || mdaAccounting.userId=='M001' ||  mdaAccounting.userId=='E880'">
								<button class="btn btn-success " type="button" ng-click="saveSubmitMda(mdaAccounting)">
									<i class="fa fa-save"></i>&nbsp; Submit
								</button>
							</span>
							
							
<!-- 							<span> -->
<!-- 								<button class="btn btn-danger " type="button" ng-click="back()"> -->
<!-- 									<i class="fa fa-arrow-left"></i>&nbsp; Back -->
<!-- 								</button> -->
<!-- 							</span> -->
                            <span>
                             <button class="btn btn-danger " type="button" ng-click="cancel()">
                              <i class="fa "></i>&nbsp; Cancel
                             </button>
                            </span>

						</div>
					</div>
				</div>
			<!-- /panel-body -->
		</div>
	</div>
</div>
