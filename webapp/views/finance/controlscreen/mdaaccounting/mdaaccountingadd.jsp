<style>
<!--
.bootstrap-datetimepicker-widget{
 z-index:10000 !important;
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
     max-width: 100%;
    width: 75%;
    position: absolute;
    top: 20%;
    left: 7%;
    margin: 0 auto;
}
-->
</style>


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
                               {{companyName}}</div>
                             </div>
                            </div>
                            <br>
                            <div class="form-group">
									<br>
									<br>
									
									<br> <br> 
									<label for="inputPassword"
										class="control-label col-md-5 bold" ng-if="remittancesOpenBal >0 && mdaAccounting.bcAmountOpenBal >0">Opening Balance : Due to Agent</label> 
										<label for="inputPassword"
										class="control-label col-md-5 bold" ng-if="remittancesOpenBal <0 && mdaAccounting.bcAmountOpenBal <0">Opening Balance : Due to Marsa Ocean</label>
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
								<td>{{exchangeRate}}</td>
								<td>{{remittancesOpenBal | number:2}}</td>
								<td>{{remittancesOpenBalbc | number:2}}</td>
								
							</tr>
						</tbody>
					</table>
				</div>
			<br>
			
			<div ng-if ="mdaAccounting.lMdaMonthlyList.length > 0">
			<div class="panel-heading bold toggleBlock-currsor" ng-click="toggleBlock('daDiv')"> DA ACCOUNTING</div>
				<div class="table-responsive " id="daDiv">
					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
							    <th class="sorting width_15" st-sort="disbursementCode">DA Number</th>
								<th class="sorting width_15" st-sort="voyageNo">Voyage</th>
								<th class="sorting width_15" st-sort="portCode">Port</th>
								<th class="sorting width_15" st-sort="sailedDate">Sailing
									Date</th>
								<th class="sorting width_10" st-sort="amountLocal">TC
									Amount</th>
								<th class="sorting width_10" st-sort="amountUsd">BC Amount</th>
								
							    <th class="width_7">Status</th>
							    <th class="width_7">PIA/PDA No.</th>
							    <th class="width_6">Action</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="ObjList in mdaAccounting.lMdaMonthlyList">
								<!-- <td class="sorting ">{{ObjList.disbursementCode}}</td> -->
								<td class="sorting "> <a ng-click="printDA(ObjList.disbursementCode)" class="tool-tip-span font-blue"> {{ObjList.disbursementCode}}</a></td>
								<td class="sorting ">{{ObjList.voyageNo}}</td>
								<td>{{ObjList.portCode}}</td>
								<td class="sorting ">{{ObjList.sailedDate}}</td>
								<td class="sorting ">{{ObjList.tcAmount | number:2}}</td>
								<td class="sorting ">{{ObjList.bcAmount | number:2}}</td>
								
							<!-- ADDED BY SUGAND  -->
							
							<td class="sorting ">{{ObjList.status}}</td>
							<td ng-if="mdaAccounting.userAgent =='False'">
							<span ng-if="ObjList.status=='Approved'"
								ng-repeat="jvno1 in ObjList.invoiceList" 
							data-ng-click="print(jvno1.text) "
								id="{{jvno1.text}}" title="Print"
								class=" tool-tip-span font-blue " data-toggle="tooltip" title="Print"
								style="cursor: pointer; color: blue;">{{jvno1.text}}</span>
							
							<!-- <span ng-if="ObjList.status=='Approved'"
								ng-repeat="jvno1 in ObjList.invoiceList"> <a
									data-ng-click="view(jvno1)"> <span
										class="tool-tip-span font-blue" class="cursor-pointer">{{jvno1.text}}</span>
								</a>
							</span> --> <span ng-if="ObjList.status=='Draft'"
								ng-repeat="inLPDA in ObjList.invoicedftList"> <a
									ng-click="view1(inLPDA.text)"> <span class="tool-tip-span" style="cursor: pointer; color: blue;">{{inLPDA.text}}</span>
								</a>

							</span></td>
							<td ng-if="mdaAccounting.userAgent =='True'">
							<span ng-if="ObjList.status=='Approved'"
								ng-repeat="jvno1 in ObjList.invoiceList" 
								id="{{jvno1.text}}" title="Print"
								class=" tool-tip-span" data-toggle="tooltip">{{jvno1.text}}</span>
							
							 <span ng-if="ObjList.status=='Draft'"
								ng-repeat="inLPDA in ObjList.invoicedftList"><span class="tool-tip-span">{{inLPDA.text}}</span>
								</span>
								</td>
							
							<td class=" td-actions text-center">
							<span
								ng-if="ObjList.status=='Submitted' && mdaAccounting.userAgent =='False' && (ObjList.disbursementCode != null && ObjList.disbursementCode != '')">
									<i class="fa fa-share  text"
									data-ng-click="viewDisProvision(ObjList)"></i>
							</span>
							
							<span
								ng-if="ObjList.status=='Pending' && (ObjList.disbursementCode == null || ObjList.disbursementCode == '')">
									<i class="fa  fa-pencil text-success text"
									data-ng-click="editDA(ObjList)"></i>
							</span>
							
							<span
								ng-if="ObjList.status=='Pending'  && (ObjList.disbursementCode != null && ObjList.disbursementCode != '')">
									<i class="fa  fa-pencil text-success text"
									data-ng-click="editDAwithCode(ObjList)"></i>
							</span>
							<!-- ADDED BY SUGAND -->
							<span
								ng-if="ObjList.status=='Pending'  && (ObjList.disbursementCode == null || ObjList.disbursementCode == '') && (mdaAccounting.userId=='M001' || mdaAccounting.userId=='E108' || mdaAccounting.userId=='E956' || mdaAccounting.userId=='E1252')">
									<i class="fa fa-hand-o-right text-primary text" aria-hidden="true"
									data-ng-click="postponePopUp(ObjList)"></i>
							</span>
							<!-- END -->
							</td>
							
							<!-- END  -->
                           		
                           		
							</tr>
						</tbody>
					</table>
				</div>
				<br>
				
				<div class="col-md-12">
						<div class="col-md-1" style="margin-left: 662px;">
							<label>Total</label>
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 107px"
									ng-model="mdaAccounting.daTotalTcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 107px;margin-left: 105px;"
									ng-model="mdaAccounting.daTotalBcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
					<br>
				<br>
			</div>	
				<!-- ADDED BY SUGAND POSTPONED DA -->
				
				<div ng-if ="mdaAccounting.postPonedList.length > 0">
				<div class="panel-heading bold toggleBlock-currsor" ng-click="toggleBlock('daDiv')"> POSTPONED DA ACCOUNTING</div>
				<div class="table-responsive " id="daDiv">
					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
							 <th class="sorting width_15" st-sort="disbursementCode">DA Number</th>
								<th class="sorting width_20" st-sort="voyageNo">Voyage</th>
								<th class="sorting width_15" st-sort="portCode">Port</th>
								<th class="sorting width_20" st-sort="sailedDate">Sailing
									Date</th>
								<th class="sorting width_15" st-sort="amountLocal">TC
									Amount</th>
								<th class="sorting width_15" st-sort="amountUsd">BC Amount</th>
								<th class="width_7">Status</th>
							    <th class="width_7">PIA/PDA No.</th>
							    <th class="width_7">Action</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="ObjList in mdaAccounting.postPonedList">
								<td class="sorting ">{{ObjList.disbursementCode}}</td>
								<td class="sorting ">{{ObjList.voyageNo}}</td>
								<td>{{ObjList.portCode}}</td>
								<td class="sorting ">{{ObjList.sailedDate}}</td>
								<td class="sorting ">{{ObjList.tcAmount | number:2}}</td>
								<td class="sorting ">{{ObjList.bcAmount | number:2}}</td>
								<td class="sorting ">{{ObjList.status}}</td>
							<td ng-if="mdaAccounting.userAgent =='False'">
							<span ng-if="ObjList.status=='Approved'"
								ng-repeat="jvno1 in ObjList.invoiceList" 
							data-ng-click="print(jvno1.text) "
								id="{{jvno1.text}}" title="Print"
								class=" tool-tip-span font-blue " data-toggle="tooltip" title="Print"
								style="cursor: pointer; color: blue;">{{jvno1.text}}</span>
							
							<!-- <span ng-if="ObjList.status=='Approved'"
								ng-repeat="jvno1 in ObjList.invoiceList"> <a
									data-ng-click="view(jvno1)"> <span
										class="tool-tip-span font-blue" class="cursor-pointer">{{jvno1.text}}</span>
								</a>
							</span> --> <span ng-if="ObjList.status=='Draft'"
								ng-repeat="inLPDA in ObjList.invoicedftList"> <a
									ng-click="view1(inLPDA.text)"> <span class="tool-tip-span" style="cursor: pointer; color: blue;">{{inLPDA.text}}</span>
								</a>

							</span></td>
							<td ng-if="mdaAccounting.userAgent =='True'">
							<span ng-if="ObjList.status=='Approved'"
								ng-repeat="jvno1 in ObjList.invoiceList" 
								id="{{jvno1.text}}" title="Print"
								class=" tool-tip-span" data-toggle="tooltip">{{jvno1.text}}</span>
							
							 <span ng-if="ObjList.status=='Draft'"
								ng-repeat="inLPDA in ObjList.invoicedftList"><span class="tool-tip-span">{{inLPDA.text}}</span>
								</span>
								</td>
							
							<!-- <td class=" td-actions text-center">
							
							
							<span
								ng-if="ObjList.status=='Pending'">
									<i class="fa  fa-pencil text-success text"
									data-ng-click="editDAPostponed(ObjList)"></i>
							</span>
							
							
							</td> -->
							
							<td class=" td-actions text-center">
							<!-- <span
								ng-if="ObjList.status=='Submitted' && mdaAccounting.userAgent =='False' && (ObjList.disbursementCode != null && ObjList.disbursementCode != '')">
									<i class="fa fa-share  text"
									data-ng-click="viewDisProvision(ObjList)"></i>
							</span> -->
							
							<span
								ng-if="ObjList.status=='Pending' && (ObjList.disbursementCode == null || ObjList.disbursementCode == '')">
									<i class="fa  fa-pencil text-success text"
									data-ng-click="editDA(ObjList)"></i>
							</span>
							
							<span
								ng-if="ObjList.status=='Pending'  && (ObjList.disbursementCode != null && ObjList.disbursementCode != '')">
									<i class="fa  fa-pencil text-success text"
									data-ng-click="editDAwithCode(ObjList)"></i>
							</span>
							
							<span
								ng-if="ObjList.status=='Pending' && ObjList.multipostpone_flag =='1'  && (ObjList.disbursementCode == null || ObjList.disbursementCode == '') && (mdaAccounting.userId=='M001' || mdaAccounting.userId=='E108' || mdaAccounting.userId=='E956' || mdaAccounting.userId=='E1252')">
									<i class="fa fa-hand-o-right text-primary text"
										data-ng-click="postponePopUp(ObjList)"></i>
								</span>
							
							</td>
							
                           		
                           		
							</tr>
						</tbody>
					</table>
				</div>
				<br>
				
				<div class="col-md-12">
						<div class="col-md-1" style="margin-left: 662px;">
							<label>Total</label>
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 107px"
									ng-model="mdaAccounting.ppTotalTcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 107px;margin-left: 105px;"
									ng-model="mdaAccounting.ppTotalBcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
					<br>
				<br>
			</div>	
				
				<!-- END POSTPONED -->
				
				
				
				
				<!-- ADDED BY SUGAND REJECTED DA -->
				<div ng-if ="mdaAccounting.rejectedDAList.length > 0">
				<div class="panel-heading bold toggleBlock-currsor" ng-click="toggleBlock('daDiv')"> REJECTED DA ACCOUNTING</div>
				<div class="table-responsive " id="daDiv">
					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="sorting width_15" st-sort="disbursementCode">DA Number</th>
								<th class="sorting width_20" st-sort="voyageNo">Voyage</th>
								<th class="sorting width_15" st-sort="portCode">Port</th>
								<th class="sorting width_20" st-sort="sailedDate">Sailing
									Date</th>
								<th class="sorting width_15" st-sort="amountLocal">TC
									Amount</th>
								<th class="sorting width_15" st-sort="amountUsd">BC Amount</th>
								<th class="width_7">Status</th>
							    <th class="width_7">PIA/PDA No.</th>
							    <th class="width_7">Action</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="ObjList in mdaAccounting.rejectedDAList">
								<td class="sorting ">{{ObjList.disbursementCode}}</td>
								<td class="sorting ">{{ObjList.voyageNo}}</td>
								<td>{{ObjList.portCode}}</td>
								<td class="sorting ">{{ObjList.sailedDate}}</td>
								<td class="sorting ">{{ObjList.tcAmount | number:2}}</td>
								<td class="sorting ">{{ObjList.bcAmount | number:2}}</td>
								
							<!-- ADDED BY SUGAND  -->
							
							<td class="sorting ">{{ObjList.status}}</td>
							<td ng-if="mdaAccounting.userAgent =='False'">
							<span ng-if="ObjList.status=='Approved'"
								ng-repeat="jvno1 in ObjList.invoiceList" 
							data-ng-click="print(jvno1.text) "
								id="{{jvno1.text}}" title="Print"
								class=" tool-tip-span font-blue " data-toggle="tooltip" title="Print"
								style="cursor: pointer; color: blue;">{{jvno1.text}}</span>
							
							<!-- <span ng-if="ObjList.status=='Approved'"
								ng-repeat="jvno1 in ObjList.invoiceList"> <a
									data-ng-click="view(jvno1)"> <span
										class="tool-tip-span font-blue" class="cursor-pointer">{{jvno1.text}}</span>
								</a>
							</span> --> <span ng-if="ObjList.status=='Draft'"
								ng-repeat="inLPDA in ObjList.invoicedftList"> <a
									ng-click="view1(inLPDA.text)"> <span class="tool-tip-span" style="cursor: pointer; color: blue;">{{inLPDA.text}}</span>
								</a>

							</span></td>
							<td ng-if="mdaAccounting.userAgent =='True'">
							<span ng-if="ObjList.status=='Approved'"
								ng-repeat="jvno1 in ObjList.invoiceList" 
								id="{{jvno1.text}}" title="Print"
								class=" tool-tip-span" data-toggle="tooltip">{{jvno1.text}}</span>
							
							 <span ng-if="ObjList.status=='Draft'"
								ng-repeat="inLPDA in ObjList.invoicedftList"><span class="tool-tip-span">{{inLPDA.text}}</span>
								</span>
								</td>
							
							<td class=" td-actions text-center">
							<!-- <span
								ng-if="ObjList.status=='Submitted' && mdaAccounting.userAgent =='False' && (ObjList.disbursementCode != null && ObjList.disbursementCode != '')">
									<i class="fa fa-share  text"
									data-ng-click="viewDisProvision(ObjList)"></i>
							</span> -->
							
							<span
								ng-if="ObjList.status=='Pending' && (ObjList.disbursementCode == null || ObjList.disbursementCode == '')">
									<i class="fa  fa-pencil text-success text"
									data-ng-click="editDA(ObjList)"></i>
							</span>
							
							<span
								ng-if="ObjList.status=='Pending'  && (ObjList.disbursementCode != null && ObjList.disbursementCode != '')">
									<i class="fa  fa-pencil text-success text"
									data-ng-click="editDAwithCode(ObjList)"></i>
							</span>
							</td>
							
							
                           		
                           		
							</tr>
						</tbody>
					</table>
				</div>
				<br>
				
				<div class="col-md-12">
						<div class="col-md-1" style="margin-left: 662px;">
							<label>Total</label>
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 107px"
									ng-model="mdaAccounting.rdaTotalTcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 107px;margin-left: 105px;"
									ng-model="mdaAccounting.rdaTotalBcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
					<br>
				<br>
			</div>	
				
				<!-- END REJECTED DA -->
			<div ng-if ="mdaAccounting.lOtherCostList.length > 0">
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
									<input type="text" class="form-control input-sm" ng-model="row.otherTCAmount| number:2" 
											name="otherTCAmount" placeholder="0.0" ng-blur="otherTCCalc(row);" disabled>
								</td>
								<td class="sorting "> 
									<input type="text" class="form-control input-sm" ng-model="row.otherBCAmount| number:2" 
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
									ng-model="mdaAccounting.otherCostTotalTcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px; margin-left: 69px;"
									ng-model="mdaAccounting.otherCostTotalBcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
				<br>
				
				<br>
				</div>
				
				<div ng-if ="mdaAccounting.lOtherdebitslist.length > 0">
					<div class="panel-heading bold toggleBlock-currsor" ng-click="toggleBlock('otherdebits')"> OTHER DEBITS</div>
				<div class="table-responsive " id="otherdebits">
					<table class="table table-striped table-hover dataTable no-footer" >
						<thead class="dataTables-Main-Head">
							<tr>
								<th colspan=1 class="width_1"></th>
								<th class="sorting width_20">Description</th>
								<th class="sorting width_10" >Ex-Rate</th>
								<th class="sorting width_15">TC Amount</th>
								<th class="sorting width_15">BC Amount</th>
								<th class="sorting width_15">Upload</th>
								
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex, row) in mdaAccounting.lOtherdebitslist" >
							<tr>
								<td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select" ><i></i></label></td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.otherdebitsDescrption" 
										name="otherdebitsdescription" ng-disabled="row.daReject == false">
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.exchangeRate" 
											name="otherdebitsExchangeRate" placeholder="0.0" ng-blur="odExRateCalc(row);"
											ng-disabled="row.daReject == false">
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.otherdebitsTCAmount" 
											name="otherdebitsTCAmount" placeholder="0.0" ng-blur="odTCCalc(row);"
											ng-disabled="row.daReject == false"
											ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" 
											oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); this.value = this.value.replace(/(\..*)\./g, '$1');">
								</td>
								<td class="sorting "> 
									<input type="text" class="form-control input-sm" ng-model="row.otherdebitsBCAmount" 
											name="otherdebitsBCAmount" placeholder="0.0"  ng-blur="odBCCalc(row);"
											ng-disabled="row.daReject == false"
											ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" 
											oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); this.value = this.value.replace(/(\..*)\./g, '$1');">
								</td>
								<td class="sorting "> 
									<input
											type="file" class="form-control input-sm"
											name="attachingcertificate"
											ng-model="row.file"
											id="file{{trIndex}}" accept=".png,.jpg,.pdf,.Pdf"
											onchange="angular.element(this).scope().uploadDocumentForDebit(this,angular.element(this).scope().$index)">
											<!-- <button class="btn btn" type="button"
												ng-click="uploadDocumentFiles(rowCollection1,$index,EssentialListForm);">Upload</button> -->
								</td>
								
							</tr>
						</tbody>
						
					</table>
					<!-- <div class="padding-right-5">
			      		<div class="col-md-4">
			          		  <button ng-click="addOtherdebitsRow(mdaAccounting.lOtherdebitslist)" class="btn btn-sm btn-info" tooltip="Add Row" type="button">
					            <i class="fa fa-plus"></i>
					           </button>
					           <button ng-click="removeOtherdebitsRow(mdaAccounting.lOtherdebitslist)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
					            <i class="fa  fa-trash-o"></i>
					           </button>
			          	</div>
			        </div> -->
				</div>
				<br>
			
				
				<div class="col-md-12">
						<div class="col-md-1" style="margin-left: 537px;">
							<label>Total</label>
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm"
									style="width: 100px;"
									ng-model="mdaAccounting.otherdebitsTotalTcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm"
									style="width: 100px;margin-left: 200px;"
									ng-model="mdaAccounting.otherdebitsTotalBcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
				
				
			
			
				<br><br><br>
				</div>
				<!-- ADDED BY SUNDAR FOR AGENCY MONITORING FEES -->
				<div ng-if ="mdaAccounting.lAgencyMonitoringFeeList.length > 0">
				<div class="panel-heading bold toggleBlock-currsor" ng-click="toggleBlock('agencyMonitoring')"> AGENCY MONITORING FEE </div>
				<div class="table-responsive ">
					<table class="table table-striped table-hover dataTable no-footer" id="agencyMonitoring">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="sorting width_30 text-left" st-sort="description">Description</th>
								<th class="sorting width_30 text-left" st-sort="totalAmount">Total Amount</th>
								<th class="sorting width_20 text-left" st-sort="splitUp">BreakUp</th>
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex, row) in mdaAccounting.lAgencyMonitoringFeeList" >
							<tr>
								<td class="sorting text-left">{{"AGENCY MONITORING FEES"}}</td>
								<td class="sorting text-left">{{row.totalAmount | number:2}}</td>
								<td class="sorting text-left"><div class="col-xs-3 pull-left" ng-if = "row.totalAmount > 0">
												<label class="line-height-30 cursor-pointer"
													data-ng-click="showSplitPopupForAgencyMonitoring(row)">
													<i class="fa fa-expand"></i>
												</label>
												<label style="
    margin-left: 20%;
" data-ng-click="exportAgencyMonitoring(row)">
												<i class="fa fa-download"></i>
												</label>
											</div></td>
							</tr>
						</tbody>
						
					</table>
				</div>
				<br>
				
				<div class="col-md-12">
						<div class="col-md-1" style="margin-left: 537px;">
							<label>Total</label>
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 100px;"
									ng-model="mdaAccounting.agencyMonitoringTotalTcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 100px;margin-left: 175px;"
									ng-model="mdaAccounting.agencyMonitoringTotalBcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
				<br>
				<br>
			</div>	
				<!-- END -->
				
			<!-- <div ng-if ="mdaAccounting.lRemittancePaidList.length > 0"> -->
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
			      		mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD - VIZ' || mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD - CHN' "> -->
						<tr ng-if="row.rpflag=='Yes'">
							<td><label class="i-checks m-b-none"> <input
									type="checkbox" ng-model="row.select"><i></i></label></td>
							<td class="sorting "><input type="text"
								class="form-control input-sm"
								ng-model="row.remitPaiddescription" name="remitPaiddescription" disabled>
							</td>
							<td class="sorting "><input type="text"
								class="form-control input-sm" ng-model="row.exchangeRate"
								name="remitPaidExchangeRate" placeholder="0.0"
								ng-blur="remitPaidExRateCalc(row);" disabled></td>
							<td class="sorting "><input type="text"
								class="form-control input-sm" ng-model="row.remitPaidTCAmount| number:2"
								name="remitPaidTCAmount" placeholder="0.0"
								ng-blur="remitPaidTCCalc(row);"
								ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
								oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); this.value = this.value.replace(/(\..*)\./g, '$1');" disabled>
							</td>
							<td class="sorting "><input type="text"
								class="form-control input-sm" ng-model="row.remitPaidBCAmount| number:2"
								name="remitPaidBCAmount" placeholder="0.0"
								ng-blur="remitPaidBCCalc(row);"
								ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
								oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); this.value = this.value.replace(/(\..*)\./g, '$1');" disabled>
							</td>
						</tr>
						
						<tr ng-if="row.rpflag=='No'">
							<td><label class="i-checks m-b-none"> <input
									type="checkbox" ng-model="row.select"><i></i></label></td>
							<td class="sorting "><input type="text"
								class="form-control input-sm"
								ng-model="row.remitPaiddescription" name="remitPaiddescription">
							</td>
							<td class="sorting "><input type="text"
								class="form-control input-sm" ng-model="row.exchangeRate"
								name="remitPaidExchangeRate" placeholder="0.0"
								ng-blur="remitPaidExRateCalc(row);"></td>
							<td class="sorting "><input type="text"
								class="form-control input-sm" ng-model="row.remitPaidTCAmount"
								name="remitPaidTCAmount" placeholder="0.0"
								ng-blur="remitPaidTCCalc(row);"
								ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
								oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); this.value = this.value.replace(/(\..*)\./g, '$1'); ">
							</td>
							<td class="sorting "><input type="text"
								class="form-control input-sm" ng-model="row.remitPaidBCAmount"
								name="remitPaidBCAmount" placeholder="0.0"
								ng-blur="remitPaidBCCalc(row);"
								ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
								oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); this.value = this.value.replace(/(\..*)\./g, '$1');">
							</td>
						</tr>

						<tr
							ng-if="(mdaAccounting.supplierName != 'MARSALINER SHIPPING (M) SDN BHD' && mdaAccounting.supplierName != 'MARSALINER SHIPPING PTE LTD'
							&& mdaAccounting.supplierName != 'QINGDAO BURNASIA INTERNATIONAL LOGISTICS CO LTD' && mdaAccounting.supplierName != 'KUKBO EXPRESS CO., LTD.' && 
			      		mdaAccounting.supplierName != 'LOGISTIC MARITIME  SERVICES' && mdaAccounting.supplierName != 'MBK LOGISTICS -MUN (AS AGENTS OF SIMA MARINE)' && 
			      		mdaAccounting.supplierName != 'MBK LOGISTICS -COK (AS AGENTS OF SIMA MARINE)' && mdaAccounting.supplierName != 'SIMA MARINE INDIA (PVT) LTD' && 
			      		mdaAccounting.supplierName != 'SIMA MARINE INDIA (PVT) LTD - VIZ' && mdaAccounting.supplierName != 'SIMA MARINE INDIA (PVT) LTD - CHN' ">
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
									<input type="text" class="form-control input-sm" ng-model="row.remitPaidTCAmount| number:2" readonly
											name="remitPaidTCAmount" placeholder="0.0"
											ng-blur="remitPaidTCCalc(row);">
								</td>
								<td class="sorting "> 
									<input type="text" class="form-control input-sm" ng-model="row.remitPaidBCAmount| number:2" readonly
											name="remitPaidBCAmount" placeholder="0.0"
											ng-blur="remitPaidBCCalc(row);" >
								</td>
							</tr>
						</tbody>
					</table>
					<div class="padding-right-5">
			      		<div class="col-md-4" ng-if="mdaAccounting.supplierName == 'MARSALINER SHIPPING (M) SDN BHD' || mdaAccounting.supplierName == 'MARSALINER SHIPPING PTE LTD'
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
			          	</div>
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
									ng-model="mdaAccounting.remittancePaidTotalTcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 107px;margin-left: 200px;"
									ng-model="mdaAccounting.remittancePaidTotalBcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
				<br>
				<br>
				
				<br>
				
			<!-- </div> -->
		</div>
		
		<div ng-if ="mdaAccounting.lAgentsCollectionMade.length > 0">	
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
								<td class="sorting ">{{row.agentTCCollectionAmount| number:2}}</td>
								<td class="sorting ">{{row.agentBCCollectionAmount| number:2}}</td>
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
									ng-model="mdaAccounting.freightModeTotalTcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 100px;margin-left: 175px;"
									ng-model="mdaAccounting.freightModeTotalBcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
				<br>
				<br>
			</div>	
			
			<!-- <div ng-if ="mdaAccounting.lRemittanceReceivedList.length > 0"> -->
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
							<tr ng-if="(mdaAccounting.supplierName == 'MARSALINER SHIPPING (M) SDN BHD' || mdaAccounting.supplierName == 'MARSALINER SHIPPING PTE LTD'
			      		|| mdaAccounting.supplierName == 'QINGDAO BURNASIA INTERNATIONAL LOGISTICS CO LTD' || mdaAccounting.supplierName == 'KUKBO EXPRESS CO., LTD.' || 
			      		mdaAccounting.supplierName == 'LOGISTIC MARITIME  SERVICES' || mdaAccounting.supplierName == 'MBK LOGISTICS -MUN (AS AGENTS OF SIMA MARINE)' || 
			      		mdaAccounting.supplierName == 'MBK LOGISTICS -COK (AS AGENTS OF SIMA MARINE)' || mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD' || 
			      		mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD - VIZ' || mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD - CHN') && mdaAccounting.lRemittanceReceivedList.length > 0 && row.rrflag=='Yes'">
								<td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select"><i></i></label></td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.remitReceiveddescription" 
										name="remitReceiveddescription" disabled>
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.exchangeRate" 
											name="remitReceivedExchangeRate" placeholder="0.0" ng-blur="remitRecExRateCalc(row);" disabled>
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.remitReceivedTCAmount| number:2" 
											name="remitReceivedTCAmount" placeholder="0.0"  ng-blur="remitRecTCCalc(row);"
											ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" 
											oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); this.value = this.value.replace(/(\..*)\./g, '$1');" disabled>
								</td>
								<td class="sorting "> 
									<input type="text" class="form-control input-sm" ng-model="row.remitReceivedBCAmount| number:2" 
											name="remitReceivedBCAmount" placeholder="0.0" ng-blur="remitRecBCCalc(row);"
											ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" 
											oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); this.value = this.value.replace(/(\..*)\./g, '$1');" disabled>
								</td>
							</tr>
							
							<tr ng-if="(mdaAccounting.supplierName == 'MARSALINER SHIPPING (M) SDN BHD' || mdaAccounting.supplierName == 'MARSALINER SHIPPING PTE LTD'
			      		|| mdaAccounting.supplierName == 'QINGDAO BURNASIA INTERNATIONAL LOGISTICS CO LTD' || mdaAccounting.supplierName == 'KUKBO EXPRESS CO., LTD.' || 
			      		mdaAccounting.supplierName == 'LOGISTIC MARITIME  SERVICES' || mdaAccounting.supplierName == 'MBK LOGISTICS -MUN (AS AGENTS OF SIMA MARINE)' || 
			      		mdaAccounting.supplierName == 'MBK LOGISTICS -COK (AS AGENTS OF SIMA MARINE)' || mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD' || 
			      		mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD - VIZ' || mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD - CHN') && mdaAccounting.lRemittanceReceivedList.length > 0 && row.rrflag=='No'">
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
							</tr>
							
							<tr ng-if="(mdaAccounting.supplierName != 'MARSALINER SHIPPING (M) SDN BHD' && mdaAccounting.supplierName != 'MARSALINER SHIPPING PTE LTD'
							&& mdaAccounting.supplierName != 'QINGDAO BURNASIA INTERNATIONAL LOGISTICS CO LTD' && mdaAccounting.supplierName != 'KUKBO EXPRESS CO., LTD.' && 
			      		mdaAccounting.supplierName != 'LOGISTIC MARITIME  SERVICES' && mdaAccounting.supplierName != 'MBK LOGISTICS -MUN (AS AGENTS OF SIMA MARINE)' && 
			      		mdaAccounting.supplierName != 'MBK LOGISTICS -COK (AS AGENTS OF SIMA MARINE)' && mdaAccounting.supplierName != 'SIMA MARINE INDIA (PVT) LTD' && 
			      		mdaAccounting.supplierName != 'SIMA MARINE INDIA (PVT) LTD - VIZ' && mdaAccounting.supplierName != 'SIMA MARINE INDIA (PVT) LTD - CHN') && mdaAccounting.lRemittanceReceivedList.length > 0 ">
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
									<input type="text" class="form-control input-sm" ng-model="row.remitReceivedTCAmount| number:2" readonly
											name="remitReceivedTCAmount" placeholder="0.0"  ng-blur="remitRecTCCalc(row);">
								</td>
								<td class="sorting "> 
									<input type="text" class="form-control input-sm" ng-model="row.remitReceivedBCAmount| number:2" readonly
											name="remitReceivedBCAmount" placeholder="0.0" ng-blur="remitRecBCCalc(row);">
								</td>
							</tr>
						</tbody>
					</table>
					<div class="padding-right-5">
			      		<div class="col-md-4" ng-if="mdaAccounting.supplierName == 'MARSALINER SHIPPING (M) SDN BHD' || mdaAccounting.supplierName == 'MARSALINER SHIPPING PTE LTD'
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
			          	</div>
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
									ng-model="mdaAccounting.remittanceReciTotalTcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 100px;margin-left: 175px;"
									ng-model="mdaAccounting.remittanceReciTotalBcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
				
				<br>
				
				<br>
			<!-- </div> -->	
			
			
			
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
								<th class="sorting width_15">Upload</th>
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
								<td class="sorting "> 
									<input
											type="file" class="form-control input-sm"
											name="attachingcertificate"
											ng-model="row.file"
											id="file{{trIndex}}" accept=".png,.jpg,.pdf,.Pdf,.xlsx"
											onchange="angular.element(this).scope().uploadDocument(this,angular.element(this).scope().$index)">
											<!-- <button class="btn btn" type="button"
												ng-click="uploadDocumentFiles(rowCollection1,$index,EssentialListForm);">Upload</button> -->
								</td>
							</tr>
						</tbody>
						
					</table>
					<div class="padding-right-5">
			      		<div class="col-md-4">
			          		  <button ng-click="addOtherCreditsRow(mdaAccounting.lOtherCreditlist)" class="btn btn-sm btn-info" tooltip="Add Row" type="button">
					            <i class="fa fa-plus"></i>
					           </button>
					           <button ng-click="removeOtherCreditsRow(mdaAccounting.lOtherCreditlist)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
					            <i class="fa  fa-trash-o"></i>
					           </button>
			          	</div>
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
									ng-model="mdaAccounting.otherCreditTotalTcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm"
									style="width: 100px;margin-left: 200px;"
									ng-model="mdaAccounting.otherCreditTotalBcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
				
				
			
			
				<br><br><br>
				
				
				
				
				<!-- SUGAND ADDED FOR FREIGHT COLLECTION MADE -->
				
				<div ng-if ="mdaAccounting.lOverDueFreightList.length > 0">
				<div class="panel-heading bold toggleBlock-currsor" ng-click="toggleBlock('remittananceReceived')"> OVERDUE FREIGHT COLLECTION MADE</div>
			
				<div class="table-responsive " id="remittananceReceived">
					<table class="table table-striped table-hover dataTable no-footer" >
						<thead class="dataTables-Main-Head">
							<tr>
								<th colspan=1 class="width_1"></th>
								<th class="sorting width_20" st-sort="claimNo">Voucher No</th>
								<th class="sorting width_20" st-sort="remitReceiveddescription">Description</th>
								<th class="sorting width_10" >Ex-Rate</th>
								<th class="sorting width_15" st-sort="amountLocal">TC Amount</th>
								<th class="sorting width_15" st-sort="amountUsd">BC Amount</th>
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex, row) in mdaAccounting.lOverDueFreightList" >
							<tr ng-if="mdaAccounting.supplierName == 'MARSALINER SHIPPING (M) SDN BHD' || mdaAccounting.supplierName == 'MARSALINER SHIPPING PTE LTD'
			      		|| mdaAccounting.supplierName == 'QINGDAO BURNASIA INTERNATIONAL LOGISTICS CO LTD' || mdaAccounting.supplierName == 'KUKBO EXPRESS CO., LTD.' || 
			      		mdaAccounting.supplierName == 'LOGISTIC MARITIME  SERVICES' || mdaAccounting.supplierName == 'MBK LOGISTICS -MUN (AS AGENTS OF SIMA MARINE)' || 
			      		mdaAccounting.supplierName == 'MBK LOGISTICS -COK (AS AGENTS OF SIMA MARINE)' || mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD' || 
			      		mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD - VIZ' || mdaAccounting.supplierName == 'SIMA MARINE INDIA (PVT) LTD - CHN' ">
								<td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select"><i></i></label></td>
								
								<td class="sorting "> <a ng-click="printReceiptVoucherDiv(row.claimNo)" class="tool-tip-span font-blue"> {{row.claimNo}}</a></td>
								
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.remitReceiveddescription" 
										name="remitReceiveddescription" readonly >
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.exchangeRate" 
											name="remitReceivedExchangeRate" placeholder="0.0" ng-blur="remitRecExRateCalc(row);" readonly>
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.remitReceivedTCAmount| number:2" 
											name="remitReceivedTCAmount" placeholder="0.0"  ng-blur="remitRecTCCalc(row);"
											ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" 
											oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); this.value = this.value.replace(/(\..*)\./g, '$1');" readonly>
								</td>
								<td class="sorting "> 
									<input type="text" class="form-control input-sm" ng-model="row.remitReceivedBCAmount| number:2" 
											name="remitReceivedBCAmount" placeholder="0.0" ng-blur="remitRecBCCalc(row);"
											ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" 
											oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); this.value = this.value.replace(/(\..*)\./g, '$1');" readonly>
								</td>
							</tr>
							
							<tr ng-if="mdaAccounting.supplierName != 'MARSALINER SHIPPING (M) SDN BHD' && mdaAccounting.supplierName != 'MARSALINER SHIPPING PTE LTD'
							&& mdaAccounting.supplierName != 'QINGDAO BURNASIA INTERNATIONAL LOGISTICS CO LTD' && mdaAccounting.supplierName != 'KUKBO EXPRESS CO., LTD.' && 
			      		mdaAccounting.supplierName != 'LOGISTIC MARITIME  SERVICES' && mdaAccounting.supplierName != 'MBK LOGISTICS -MUN (AS AGENTS OF SIMA MARINE)' && 
			      		mdaAccounting.supplierName != 'MBK LOGISTICS -COK (AS AGENTS OF SIMA MARINE)' && mdaAccounting.supplierName != 'SIMA MARINE INDIA (PVT) LTD' && 
			      		mdaAccounting.supplierName != 'SIMA MARINE INDIA (PVT) LTD - VIZ' && mdaAccounting.supplierName != 'SIMA MARINE INDIA (PVT) LTD - CHN' ">
								<td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select"><i></i></label></td>
								<td class="sorting "> <a ng-click="printReceiptVoucherDiv(row.claimNo)" class="tool-tip-span font-blue"> {{row.claimNo}}</a></td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.remitReceiveddescription" readonly
										name="remitReceiveddescription" >
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.exchangeRate" readonly
											name="remitReceivedExchangeRate" placeholder="0.0" ng-blur="remitRecExRateCalc(row);">
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.remitReceivedTCAmount| number:2" readonly
											name="remitReceivedTCAmount" placeholder="0.0"  ng-blur="remitRecTCCalc(row);">
								</td>
								<td class="sorting "> 
									<input type="text" class="form-control input-sm" ng-model="row.remitReceivedBCAmount| number:2" readonly
											name="remitReceivedBCAmount" placeholder="0.0" ng-blur="remitRecBCCalc(row);">
								</td>
							</tr>
						</tbody>
					</table>
					<div class="padding-right-5">
			      		<div class="col-md-4" ng-if="mdaAccounting.supplierName == 'MARSALINER SHIPPING (M) SDN BHD' || mdaAccounting.supplierName == 'MARSALINER SHIPPING PTE LTD'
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
			          	</div>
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
									ng-model="mdaAccounting.overduefreightModeTotalTcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 100px;margin-left: 175px;"
									ng-model="mdaAccounting.overduefreightModeTotalBcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
				
				<br>
				
				<br>
			</div>	
				
				<!-- END -->
				
				<!-- SUGAND ADDED FOR SET OFF -->
				
				<div ng-if ="mdaAccounting.lSetOffList.length > 0">
				<div class="panel-heading bold toggleBlock-currsor" ng-click="toggleBlock('setOff')"> SET OFF</div>
			
				<div class="table-responsive " id="remittananceReceived">
					<table class="table table-striped table-hover dataTable no-footer" >
						<thead class="dataTables-Main-Head">
							<tr>
								<th colspan=1 class="width_1"></th>
								<th class="sorting width_20" st-sort="claimNo">Voucher No</th>
								<th class="sorting width_20" st-sort="claimNo">Narration</th>
								<th class="sorting width_20" st-sort="remitReceiveddescription">Voucher Date</th>
								<th class="sorting width_10" >Ex-Rate</th>
								<th class="sorting width_15" st-sort="amountLocal">TC Amount</th>
								<th class="sorting width_15" st-sort="amountUsd">BC Amount</th>
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex, row) in mdaAccounting.lSetOffList" >
							<tr>
								<td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select"><i></i></label></td>
								
								<td class="sorting "> <a ng-click="printPurchaseInvoice(row.voucherNo)" class="tool-tip-span font-blue"> {{row.voucherNo}}</a></td>
								
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.description" 
										name="description" readonly >
								</td>
								
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.voucherDate" 
										name="voucherDate" readonly >
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.exchangeRate" 
											name="exchangeRate" placeholder="0.0" readonly>
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.setOffTCAmount| number:2" 
											name="setOffTCAmount" placeholder="0.0"  
											ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" 
											oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); this.value = this.value.replace(/(\..*)\./g, '$1');" readonly>
								</td>
								<td class="sorting "> 
									<input type="text" class="form-control input-sm" ng-model="row.setOffBCAmount| number:2" 
											name="setOffBCAmount" placeholder="0.0" 
											ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" 
											oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); this.value = this.value.replace(/(\..*)\./g, '$1');" readonly>
								</td>
							</tr>
							
							
						</tbody>
					</table>
					
				</div>
				<br>
				
				
				<div class="col-md-12">
						<div class="col-md-1" style="margin-left: 537px;">
							<label>Total</label>
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 100px;"
									ng-model="mdaAccounting.setOffTCAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 100px;margin-left: 175px;"
									ng-model="mdaAccounting.setOffBCAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
				
				<br>
				
				<br>
			</div>	
				
				<!-- END -->
				
				<div class="col-md-12" ng-if="mdaAccounting.exgAmount != 0 || mdaAccounting.exgAmountTC != 0">
						<div class="col-md-4" >
							<label for="inputPassword" class="bold" ng-if="mdaAccounting.exgAmount >0 || mdaAccounting.exgAmountTC > 0" >Exchange Rate Gain</label> 
							<label for="inputPassword" class="bold" ng-if="mdaAccounting.exgAmount <0 || mdaAccounting.exgAmountTC <0" >Exchange Rate Loss</label> 
						</div>
						<div class="col-md-6" ></div>
						<div class="col-md-1" >
							
							<div >
								<input type="text" class="form-control input-sm" style="width: 120px;margin-left: -72px;"
									ng-model="mdaAccounting.exgAmount| number:2" disabled
									name="exgAmount">
							</div>
						</div>
						<div class="col-md-1" >
							
							<div >
								<input type="text" class="form-control input-sm" style="width: 120px;margin-left: -584px;"
									ng-model="mdaAccounting.exgAmountTC| number:2" disabled
									name="exgAmount">
							</div>
						</div>
				</div> <br/><br/><br/>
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
										ng-model="mdaAccounting.closingTcAmount| number:2" disabled
										name="closingTcAmount">
								</div>
							</div>
							<div class="col-md-2" >
								<label style="margin-left: -11px;">Closing Bc Amount</label>
								
							</div>
							<div class="col-md-2" >
								
								<div >
									<input type="text" class="form-control input-sm" style="width: 120px;margin-left: -72px;"
										ng-model="mdaAccounting.closingBcAmount| number:2" disabled
										name="closingTcAmount">
								</div>
							</div>
					</div>
					
					<br>
					<br>
			
			<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
<a id="AMFExport" style="display: none" href="amfPath/AgencyMonitoringFee.xls"
							download="AgencyMonitoringFee.xls"></a>
							<span>
								<button class="btn btn-success " type="button" ng-click="saveMda()" ng-disabled="btnDisabled">
									<i class="fa fa-save"></i>&nbsp; Save
								</button>
							</span>
							
							 
							<span ng-if="mdaAccounting.userAgent !='True' &&  mdaAccounting.userId=='E880' && (mdaAccounting.supplierName == 'MARSALINER SHIPPING PTE LTD' || mdaAccounting.supplierName == 'QINGDAO BURNASIA INTERNATIONAL LOGISTICS CO LTD' 
							|| mdaAccounting.supplierName == 'TRANSWORLD GLS (S) PTE LTD')">
								<button class="btn btn-success " type="button" ng-click="saveSubmitMda(mdaAccounting)" ng-disabled="btnDisabled">
									<i class="fa fa-save"></i>&nbsp; Submit
								</button>
							</span>
							
							
							<span ng-if="(mdaAccounting.userAgent=='True' || mdaAccounting.userId=='M001') && mdaAccounting.supplierName != 'MARSALINER SHIPPING PTE LTD'">
								<button class="btn btn-success " type="button" ng-click="saveSubmitMda(mdaAccounting)" ng-disabled="btnDisabled">
									<i class="fa fa-save"></i>&nbsp; Submit
								</button>
							</span>
							
							<span ng-if="(mdaAccounting.userAgent=='True' || mdaAccounting.userId=='M001') && mdaAccounting.supplierName == 'MARSALINER SHIPPING PTE LTD'">
								<button class="btn btn-success " type="button" ng-click="openDatePopupAMF(mdaAccounting)" ng-disabled="btnDisabled">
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

<!--  ADDED BY SUGAND -->

<script type="text/ng-template" id="postPonePopup"> 

<div class="padding-0">
 <div class="panel panel-default padding-0">
  <div class="panel-heading font-bold">CONFIRMATION</div>
  <div class="panel-body">
   <div>Are you sure want to postpone the DA ?</div>
   <div class="form-actions">
    <div class="row">
     <div class="col-md-12">
      <button ng-model="add" class="btn btn-success" type="submit" class="btn btn-success" ng-click="confirmEntirePostpone()">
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

<script type="text/ng-template" id="agencymonitoringsubmitpopup">  
 
<div class="wrapper-md">
  <div class="panel-body float-right padding-0">
    <div class="row">
    <div class="col-md-12">
     <fieldset>
      <legend>Agency Monitoring Fee Date</legend>
      <div class="form-group">
             <label class="col-md-5 control-label line-height-30">Agency Monitoring Fee Date<span style="color:red;">*</span></label>
             <div class="col-md-3 inputGroupContainer">
                <div class="input-group input-append date" id="estimate_approve_Date">
                 <input type="text" class="form-control input-sm" name="approvedDt" id="approvedDt"
                 ng-model="mdaAccounting.amfSubmitDate"  placeholder='dd/mm/yyyy' friendly-name="approvedDt"/>
                 <span class="input-group-addon add-on">
                   <span class="glyphicon glyphicon-calendar"></span>
                 </span>
              </div>
             </div>
          </div>
     </fieldset>
    </div>
   </div>
   <div class="row">
        <div class="col-md-12">        
          <div class="form-actions m-b-none">          
            <button class="btn btn-info" type="button" ng-click="confirm()">OK</button>
      <button class="btn btn-danger" ng-click="closePopup()">Cancel</button>           
          </div>
        </div>
       </div>
  </div>
 </div>
  </script>