<style>
.toggleBlock-currsor {
	cursor: pointer;
}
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
									<div class="col-md-8">{{mdaAccounting.supplierName}}</div>
								</div>
							</div>

							<div class="col-md-4">
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-5 bold">Month
										:</label>
									<div class="col-md-7">{{mdaAccounting.monthOfYear}}</div>
								</div>
							</div>
							<div class="col-md-4">
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-5 bold">Company
										:</label>
									<div class="col-md-7">{{companyName}}</div>
								</div>
							</div>

							<div class="col-md-12">
								<div class="form-group">
									<br>
									<br>
									<!--  <label for="inputPassword" class="control-label col-md-5 bold">Opening Balance    
                               :  </label> -->
									<br> <br> <label for="inputPassword"
										class="control-label col-md-5 bold"
										ng-if="remittancesOpenBal >0 && remittancesOpenBal >0">Opening
										Balance : Due to Agent</label> <label for="inputPassword"
										class="control-label col-md-5 bold"
										ng-if="remittancesOpenBal <0 && remittancesOpenBal <0">Opening
										Balance : Due to Marsa Ocean</label>
										
									<table class="table table-striped table-hover dataTable no-footer">
										<thead class="dataTables-Main-Head">
											<tr>
												<th>Exchange Rate
												</td>
												<th>TC Amount
												</td>
												<th>BC Amount
												</td>
											</tr>
										<tbody class="dataTables-Main-Body">





											<tr>
												<td>{{remittancesOpenBal/remittancesOpenBalbc |
													number:2 }}</td>
												<td>{{remittancesOpenBal | number:2}}</td>
												<td>{{remittancesOpenBalbc | number:2}}</td>

											</tr>


											<!-- <tr ng-if="mdaAccounting.month !=5 " >
											<td>{{remittancesOpenBal/remittancesOpenBalbc | number:2 }}</td>
											<td>{{remittancesOpenBal | number:2}}</td>
											<td>{{remittancesOpenBalbc | number:2}}</td>

										</tr> -->
											<!-- <tr
												ng-if="mdaAccounting.month ==6 && mdaAccounting.supplierCode == 'VMBK0002'">
												<td>{{mdaAccounting.exchangeRate}}</td>
												<td>{{mdaAccounting.tcAmountOpenBal | number:2}}</td>
												<td>{{mdaAccounting.bcAmountOpenBal | number:2}}</td>

											</tr>


											<tr
												ng-if="mdaAccounting.month ==6 && mdaAccounting.supplierCode != 'VMBK0002'">
												<td>{{mdaAccounting.exchangeRate}}</td>
												<td>{{remittancesOpenBal | number:2}}</td>
												<td>{{remittancesOpenBalbc | number:2}}</td>

											</tr> -->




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
									<div class="col-md-8">{{mdaAccounting.supplierName}}</div>
								</div>
							</div>
							
			<div class="col-md-4">
				<div class="form-group">
					<label for="inputPassword" class="control-label col-md-5 bold">Month :</label>
									<div class="col-md-7">{{mdaAccounting.monthOfYear}}</div>
								</div>
							</div>
				
				<div class="col-md-4">
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-5 bold">Company
										:</label>
									<div class="col-md-7">{{companyName}}</div>
								</div>
							</div>
							<br>
							<div class="form-group">
									<br>
									<br>
									<!--  <label for="inputPassword" class="control-label col-md-5 bold">Opening Balance    
                               :  </label> -->
									<br> <br> <label for="inputPassword"
										class="control-label col-md-5 bold"
										ng-if="remittancesOpenBal >0 && remittancesOpenBal >0">Opening
										Balance : Due to Agent</label> <label for="inputPassword"
										class="control-label col-md-5 bold"
										ng-if="remittancesOpenBal <0 && remittancesOpenBal <0">Opening
										Balance : Due to Marsa Ocean</label>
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
							<td class="sorting ">{{remittancesOpenBal/remittancesOpenBalbc | number:2 }}</td>
							<td>{{remittancesOpenBal | number:2}}</td>
							<td class="sorting ">{{remittancesOpenBalbc | number:2}}</td>

						</tr>
					</tbody>
				</table>
			</div>
			
			<br>
			<br>
			
			<div ng-if ="mdaAccounting.lMdaMonthlyList.length > 0">
			<div class="panel-heading bold toggleBlock-currsor"
				ng-click="toggleBlock('daDiv')">DA ACCOUNTING</div>
			<div class="table-responsive " id="daDiv">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
						    <th class="sorting width_15" st-sort="disbursementCode">DA Number</th>
							<th class="sorting width_15" st-sort="voyageNo">Voyage</th>
							<th class="sorting width_15" st-sort="portCode">Port</th>
							<th class="sorting width_15" st-sort="sailedDate">Sailing
								Date</th>
							<th class="sorting width_10" st-sort="amountLocal">TC Amount</th>
							<th class="sorting width_10" st-sort="amountUsd">BC Amount</th>
							<%-- <security:authorize access="hasRole('${form_code}_${approve}')"> --%>
							<th class="width_7">Status</th>
							<th class="width_7">PIA/PDA No.</th>

							<th class="width_6">Action</th>
							<%-- 								</security:authorize>
 --%>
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
							<td class="sorting ">{{ObjList.tcAmount| number:2}}</td>
							<td class="sorting ">{{ObjList.bcAmount| number:2}}</td>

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
							
							<!-- <span ng-if="ObjList.status=='Approved'"
								ng-repeat="jvno1 in ObjList.invoiceList"> <a
									data-ng-click="view(jvno1)"> <span
										class="tool-tip-span font-blue" class="cursor-pointer">{{jvno1.text}}</span>
								</a>
							</span> --> <span ng-if="ObjList.status=='Draft'"
								ng-repeat="inLPDA in ObjList.invoicedftList"><span class="tool-tip-span">{{inLPDA.text}}</span>
								</span>
								</td>
							<!-- <td>
	                                <span ng-if="ObjList.status=='Draft'" ng-repeat="inLPDA in ObjList.invoicedftList">
	                                		<span  class="tool-tip-span">{{inLPDA.text}}</span>
	                                </span>
                               </td> -->
							<td class=" td-actions text-center"><span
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
								ng-if="ObjList.status=='Pending' && (ObjList.disbursementCode != null && ObjList.disbursementCode != '')">
									<i class="fa  fa-pencil text-success text"
									data-ng-click="editDAwithCode(ObjList)"></i>
							</span>
							
							<span
								ng-if="ObjList.status=='Pending'  && (ObjList.disbursementCode == null || ObjList.disbursementCode == '') && (userCode=='M001' || userCode=='E108' || userCode=='E956' || userCode=='E1252')">
									<i class="fa fa-hand-o-right text-primary text" aria-hidden="true"
									data-ng-click="postponePopUp(ObjList)"></i>
							</span>
							
							
							</td>




							<%-- 								<security:authorize access="hasRole('${form_code}_${approve}')">
 --%>
							<!-- <td class=" td-actions text-center" ><span ng-if="ObjList.status=='Pending'"> <i
										class="fa fa-share" title="Approve"
										data-ng-click="viewDisProvision(ObjList)"></i>
								</span>   
								<span ng-if="ObjList.status=='Approved'" ng-repeat="jvno1 in ObjList.invoicedftList">
                                	<a ng-click="view(jvno1.text)"> 
                                      <span  class="tool-tip-span font-blue">{{jvno1.text}}</span>
                                    </a>
                                </span>
                               
								                         
                           		</td>
                           		 -->


							<%--                            		</security:authorize>
 --%>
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
									<input type="text" class="form-control input-sm"
										style="margin-left: 203px"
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
									<input type="text" class="form-control input-sm"
										style="margin-left: 207px"
										ng-model="mdaAccounting.daTotalBcAmount" disabled
										name="closingTcAmount">
								</div>

							</div>

						</fieldset>
					</div>
				</div>
			</div> -->
			
			<div class="col-md-12">
						<div class="col-md-1" style="margin-left: 500px;">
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
									style="width: 107px;margin-left: 63px;"
									ng-model="mdaAccounting.daTotalBcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
					<br>
			<br>
     </div>


			<!-- 				<div class="table-responsive " id="daDiv">
					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
									<th class="sorting width_20" st-sort="voyageNo">Voyage</th>
								<th class="sorting width_15" st-sort="portCode">Port</th>
								<th class="sorting width_20" st-sort="sailedDate">Sailing Date</th>
								<th class="sorting width_20" >Description</th>
								<th class="sorting width_15" >TC Amount</th>
								<th class="sorting width_15" >BC Amount</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" >
										<td class="sorting ">{{ObjList.voyageNo}}</td>
								<td>{{ObjList.portCode}}</td>
								<td class="sorting ">{{ObjList.sailedDate}}</td>
								<td class="sorting ">{{ObjList.description}}</td>
								<td class="sorting ">{{ObjList.tcAmount}}</td>
								<td class="sorting ">{{ObjList.bcAmount}}</td>
							</tr>
						</tbody>
					</table>
				</div> -->
				
				
				
				
				
				<!--  ADDED BY SUGAND FOR POSTPONED DA -->
				<div ng-if ="mdaAccounting.postPonedList.length > 0">
				<div class="panel-heading bold toggleBlock-currsor"
				ng-click="toggleBlock('daDiv')">POSTPONED DA ACCOUNTING</div>
			<div class="table-responsive " id="daDiv">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
						<th class="sorting width_15" st-sort="disbursementCode">DA Number</th>
							<th class="sorting width_20" st-sort="voyageNo">Voyage</th>
							<th class="sorting width_15" st-sort="portCode">Port</th>
							<th class="sorting width_20" st-sort="sailedDate">Sailing
								Date</th>
							<th class="sorting width_15" st-sort="amountLocal">TC Amount</th>
							<th class="sorting width_15" st-sort="amountUsd">BC Amount</th>
							<%-- <security:authorize access="hasRole('${form_code}_${approve}')"> --%>
							<th class="width_7">Status</th>
							<th class="width_7">PIA/PDA No.</th>

							<th class="width_7">Action</th>
							<%-- 								</security:authorize>
 --%>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="ObjList in mdaAccounting.postPonedList">
							<td class="sorting ">{{ObjList.disbursementCode}}</td>
							<td class="sorting ">{{ObjList.voyageNo}}</td>
							<td>{{ObjList.portCode}}</td>
							<td class="sorting ">{{ObjList.sailedDate}}</td>
							<td class="sorting ">{{ObjList.tcAmount| number:2}}</td>
							<td class="sorting ">{{ObjList.bcAmount| number:2}}</td>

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
							
							<!-- <span ng-if="ObjList.status=='Approved'"
								ng-repeat="jvno1 in ObjList.invoiceList"> <a
									data-ng-click="view(jvno1)"> <span
										class="tool-tip-span font-blue" class="cursor-pointer">{{jvno1.text}}</span>
								</a>
							</span> --> <span ng-if="ObjList.status=='Draft'"
								ng-repeat="inLPDA in ObjList.invoicedftList"><span class="tool-tip-span">{{inLPDA.text}}</span>
								</span>
								</td>
							<!-- <td>
	                                <span ng-if="ObjList.status=='Draft'" ng-repeat="inLPDA in ObjList.invoicedftList">
	                                		<span  class="tool-tip-span">{{inLPDA.text}}</span>
	                                </span>
                               </td> -->
							<td class=" td-actions text-center"><span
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
								ng-if="ObjList.status=='Pending' && (ObjList.disbursementCode != null && ObjList.disbursementCode != '')">
									<i class="fa  fa-pencil text-success text"
									data-ng-click="editDAwithCode(ObjList)"></i>
							</span>
							</td>




							<%-- 								<security:authorize access="hasRole('${form_code}_${approve}')">
 --%>
							<!-- <td class=" td-actions text-center" ><span ng-if="ObjList.status=='Pending'"> <i
										class="fa fa-share" title="Approve"
										data-ng-click="viewDisProvision(ObjList)"></i>
								</span>   
								<span ng-if="ObjList.status=='Approved'" ng-repeat="jvno1 in ObjList.invoicedftList">
                                	<a ng-click="view(jvno1.text)"> 
                                      <span  class="tool-tip-span font-blue">{{jvno1.text}}</span>
                                    </a>
                                </span>
                               
								                         
                           		</td>
                           		 -->


							<%--                            		</security:authorize>
 --%>
						</tr>
					</tbody>
				</table>
			</div>




			<br>
			
			<div class="col-md-12">
						<div class="col-md-1" style="margin-left: 500px;">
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
									style="width: 107px;margin-left: 63px;"
									ng-model="mdaAccounting.ppTotalBcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
					<br>
			<br>
				
				
				
				<!--  END -->
				
				
				<!-- ADDED BY SUGAND  -->
				
				<br>
			<br>
			</div>
			
			<div ng-if ="mdaAccounting.rejectedDAList.length > 0">
			<div class="panel-heading bold toggleBlock-currsor"
				ng-click="toggleBlock('daDiv')">REJECTED DA ACCOUNTING</div>
			<div class="table-responsive " id="daDiv">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
						    <th class="sorting width_15" st-sort="disbursementCode">DA Number</th>
							<th class="sorting width_15" st-sort="voyageNo">Voyage</th>
							<th class="sorting width_15" st-sort="portCode">Port</th>
							<th class="sorting width_15" st-sort="sailedDate">Sailing
								Date</th>
							<th class="sorting width_10" st-sort="amountLocal">TC Amount</th>
							<th class="sorting width_10" st-sort="amountUsd">BC Amount</th>
							<%-- <security:authorize access="hasRole('${form_code}_${approve}')"> --%>
							<th class="width_7">Status</th>
							<th class="width_7">PIA/PDA No.</th>

							<th class="width_6">Action</th>
							<%-- 								</security:authorize>
 --%>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="ObjList in mdaAccounting.rejectedDAList">
							<td class="sorting ">{{ObjList.disbursementCode}}</td>
							<td class="sorting ">{{ObjList.voyageNo}}</td>
							<td>{{ObjList.portCode}}</td>
							<td class="sorting ">{{ObjList.sailedDate}}</td>
							<td class="sorting ">{{ObjList.tcAmount| number:2}}</td>
							<td class="sorting ">{{ObjList.bcAmount| number:2}}</td>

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
							
							<!-- <span ng-if="ObjList.status=='Approved'"
								ng-repeat="jvno1 in ObjList.invoiceList"> <a
									data-ng-click="view(jvno1)"> <span
										class="tool-tip-span font-blue" class="cursor-pointer">{{jvno1.text}}</span>
								</a>
							</span> --> <span ng-if="ObjList.status=='Draft'"
								ng-repeat="inLPDA in ObjList.invoicedftList"><span class="tool-tip-span">{{inLPDA.text}}</span>
								</span>
								</td>
							<!-- <td>
	                                <span ng-if="ObjList.status=='Draft'" ng-repeat="inLPDA in ObjList.invoicedftList">
	                                		<span  class="tool-tip-span">{{inLPDA.text}}</span>
	                                </span>
                               </td> -->
							<td class=" td-actions text-center"><span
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
								ng-if="ObjList.status=='Pending' && (ObjList.disbursementCode != null && ObjList.disbursementCode != '')">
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
						<div class="col-md-1" style="margin-left: 500px;">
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
									style="width: 107px;margin-left: 63px;"
									ng-model="mdaAccounting.rdaTotalBcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
					<br>
			<br>
      </div>


			
				
				<!-- END -->

           <div ng-if ="mdaAccounting.lOtherCostList.length > 0">
			<div class="panel-heading bold toggleBlock-currsor"
				ng-click="toggleBlock('othercostdiv')">OTHER COST ITEM</div>

			<div class="table-responsive " id="othercostdiv">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting width_20">Description</th>
							<th class="sorting width_10">Claim No.</th>
						   <th class="sorting width_10"> level 1 Approver</th>
							<th class="sorting width_10">level 1 Remarks{{isAgent}}</th>
							<!-- <th class="sorting width_10">level 2 Approver</th> -->
							<th class="sorting width_10">level 2 Remarks</th> 
							<th ng-if="mdaAccounting.userAgent == 'False'" class="sorting width_10">Cost to</th>
							<th class="sorting width_10">Voyage</th>
							<th class="sorting width_10">TC Amount</th>
							<th class="sorting width_10">BC Amount</th>
							
							<th class="width_7">Status</th>
							<th class="width_7">Invoice No.</th>

							<th class="width_7">Action</th>
						</tr>
					</thead>

					<tbody ng-repeat="(trIndex, row) in mdaAccounting.lOtherCostList">
						<tr>
							<td class="sorting ">{{row.otherdescription}}</td>
							<td class="sorting "><a ng-click="viewClaim(row.agentId)"
								class="tool-tip-span font-blue"> {{row.agentNewId}}</a></td>
							<td class="sorting ">{{row.approverOne}}</td>
							<td class="sorting ">{{row.oneCmt}}</td>
						    <!-- <td class="sorting ">{{row.approverTwo}}</td> -->
							<td class="sorting ">{{row.twoCmt}}</td>
							<td ng-if="mdaAccounting.userAgent == 'False'" class="sorting ">{{row.costTo}}</td>
							<td class="sorting ">{{row.voyage}}</td>
							<td class="sorting ">{{row.otherTCAmount| number:2}}</td>
							<td class="sorting ">{{row.otherBCAmount| number:2}}</td>
							
							<td class="sorting ">{{row.claimStatus}}</td>
							<!-- <td><span ng-if="ObjList.status=='Approved'"
								ng-repeat="jvno1 in ObjList.invoiceList"> <a
									ng-click="view(jvno1.text)"> <span
										class="tool-tip-span font-blue">{{jvno1.text}}</span>
								</a>
							</span> <span ng-if="ObjList.status=='Draft'"
								ng-repeat="inLPDA in ObjList.invoicedftList"> <a
									ng-click="view(inLPDA.text)"> <span class="tool-tip-span">{{inLPDA.text}}</span>
								</a>

							</span></td> -->
							<!-- <td><span ng-if="ObjList.status=='Approved'"
								 ng-repeat="(trIndex, row) in mdaAccounting.lOtherCostList"
							data-ng-click="print(row.piNo) "
								id="{{row.piNo}}" title="Print"
								class=" tool-tip-span font-blue " data-toggle="tooltip" title="Print"
								style="cursor: pointer; color: blue;">{{row.piNo}}</span>
								</td> -->
							
<!-- 							<td class="sorting" style="color: blue" data-ng-click="viewpurchase(row.piNo)">{{row.piNo}}</td>
 -->							
								
						<td ng-if="mdaAccounting.userAgent =='False'">
							<span ng-if="row.claimStatus=='Approved'"
							data-ng-click="print1(row.piNo) "
								id="{{row.piNo}}" title="Print"
								class=" tool-tip-span font-blue " data-toggle="tooltip" title="Print"
								style="cursor: pointer; color: blue;">{{row.piNo}}</span>
							
							<!-- COMMENTED BY SUGAND FOR ACCESS ISSUE-->
							  <span ng-if="row.claimStatus=='Draft'"
								id="{{row.piNo}}" 
									ng-click="view2(row.piNo)"class="tool-tip-span" style="cursor: pointer; color: blue;">{{row.piNo}}</span>
									
									<!-- END -->
									
									<!-- <span ng-if="row.claimStatus=='Draft'"
								id="{{row.piNo}}" 
									class="tool-tip-span" style="cursor: pointer; color: blue;">{{row.piNo}}</span> -->
									
								</a>

							</span></td>
						<td ng-if="mdaAccounting.userAgent =='True'">
							<span ng-if="row.claimStatus=='Approved'"
								id="{{row.piNo}}" title="Print"
								class=" tool-tip-span" data-toggle="tooltip" title="Print">{{row.piNo}}</span>
							
							 <span ng-if="row.claimStatus=='Draft'"
								id="{{row.piNo}}"  class="tool-tip-span">{{row.piNo}}</span>
								</a>

							</span></td>
							
							
							<td class=" td-actions text-center"> <span ng-if="row.claimStatus=='Pending' && mdaAccounting.userAgent =='False' && (row.accountHeadCode == null || row.accountHeadCode == '')"> 
									<i class="fa fa-share  text"
									data-ng-click="approveClaim(row)"></i>
							 </span> </td>
									
						</tr>
					</tbody>
				</table>
			</div>

			<br>

			<!-- <div class="row">
				<div class="col-md-12">
					<div class="col-sm-12 col-md-4 ol-lg-4">
						<fieldset>

							<div class="form-group form-group-label-left">

								<label class="col-md-5 col-md-offset-1 control-label ">Total</label>
								<div class="col-md-4">
									<input type="text" class="form-control input-sm"
										style="margin-left: 307px"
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
									<input type="text" class="form-control input-sm"
										style="margin-left: 477px"
										ng-model="mdaAccounting.otherCostTotalBcAmount" disabled
										name="closingTcAmount">
								</div>

							</div>

						</fieldset>
					</div>
				</div>
			</div> -->
			
			<div class="col-md-12">
						<div class="col-md-1" style="margin-left: 660px;">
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
								
								<th class="sorting width_20">Inv No</th>
								<th class="sorting width_20">Description</th>
								<th class="sorting width_10" >Ex-Rate</th>
								<th class="sorting width_15">TC Amount</th>
								<th class="sorting width_15">BC Amount</th>
								<th class="sorting width_15">Status</th>
								<th class="width_7">Attachment</th>
								<th class="width_7">Invoice No.</th>
								<th class="sorting width_5">Action</th>
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex, row) in mdaAccounting.lOtherdebitslist" >
							<tr>
							
							<td class="sorting "><span> <a
									ng-click="viewGeneralInvoice(row.generalInvoiceNo)"> <span
										tooltip="{{row.generalInvoiceNo}}"
										class="tool-tip-span font-blue">{{row.generalInvoiceNo}}</span>
								</a></span> <!-- <span> <span
									tooltip="{{row.generalInvoiceNo}}"
									class="tool-tip-span">{{row.generalInvoiceNo}}</span>
							</span> -->
							</td>
								
								<td class="sorting ">{{row.otherdebitsDescrption}}
									
								</td>
								<td class="sorting ">{{row.exchangeRate}}
								
								</td>
								<td class="sorting ">{{row.otherdebitsTCAmount| number:2}}
								
								</td>
								<td class="sorting ">{{row.otherdebitsBCAmount| number:2}}
								
								</td>
								<td class="sorting ">{{row.pinStatus}}
								
								</td>

							    <td style="text-align: center"
								   ng-show="row.file!='' && row.file!=null"><a id="lnk"
								   href="{{row.file}}" target="_blank"
								   style="border-bottom-style: none;"> <img id="imgPhoto"
									ng-src="css/images/File.png">
							     </a></td>


							<!-- <td>
							<span ng-if="row.odStatus=='Approved'"
							data-ng-click="print1(row.pinNo) "
								id="{{row.pinNo}}" title="Print"
								class=" tool-tip-span font-blue " data-toggle="tooltip" title="Print"
								style="cursor: pointer; color: blue;">{{row.pinNo}}</span>
							
							 <span ng-if="row.odStatus=='' || row.odStatus=null"
								id="{{row.pinNo}}" 
									ng-click="view2(row.piNo)"class="tool-tip-span" style="cursor: pointer; color: blue;">{{row.pinNo}}</span>
								</a>

							</span></td>
								
								<td class=" td-actions text-center"> <span ng-if="row.odStatus=='' || row.odStatus==null"> 
									<i class="fa fa-share  text"
									data-ng-click="GIApproval(row)"></i>
							 </span> </td> -->
							 
							
							 
							 <td>
							<span ng-if="row.pinStatus=='Approved'"
							data-ng-click="print1(row.pinNo) "
								id="{{row.pinNo}}" title="Print"
								class=" tool-tip-span font-blue " data-toggle="tooltip" title="Print"
								style="cursor: pointer; color: blue;">{{row.pinNo}}</span>
							
							 <span ng-if="row.pinStatus=='Draft'"
								id="{{row.pinNo}}" 
									>{{row.pinNo}}</span>
								</a>

							</span></td>
						<!-- <td ng-if="row.pinStatus =='Pending'">
							<span ng-if="row.odStatus=='' || row.odStatus==null"
								id="{{row.pinNo}}" title="Print"
								class=" tool-tip-span" data-toggle="tooltip" title="Print">{{row.pinNo}}</span>
							
							 <span ng-if="row.claimStatus=='Pending'"
								id="{{row.pinNo}}"  class="tool-tip-span">{{row.pinNo}}</span>
								</a>

							</span></td> -->
							
							<td class=" td-actions text-center"> <span ng-if="row.odStatus=='' || row.odStatus==null && row.pinStatus!='Rejected'"> 
									<i class="fa fa-share  text"
									data-ng-click="GIApproval(row)"></i>
							 </span> </td>
							 
							 
								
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
			        </div>  -->
			        
			        				<br><br>
			        
			        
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
				<br>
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
								<th class="sorting width_17 text-left" st-sort="splitUp">BreakUp</th>
								<th class="width_8">Submitted PIA No.</th>
								<th class="width_8">Approved PIA No.</th>
								<th class="sorting width_7">Action</th>
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex, row) in mdaAccounting.lAgencyMonitoringFeeList" >
							<tr>
								<td class="sorting text-left">{{"AGENCY MONITORING FEES"}}</td>
								<td class="sorting text-left">{{row.agencyMonitoringBCAmount}}</td>
								<td class="sorting text-left"><div class="col-xs-3 pull-left" ng-if = "row.agencyMonitoringBCAmount > 0">
												<label class="line-height-30 cursor-pointer"
													data-ng-click="showSplitPopupForAgencyMonitoring(row)">
													<i class="fa fa-expand"></i>
												</label>
												<label style=" margin-left: 20%;" data-ng-click="exportAgencyMonitoring(row)">
												<i class="fa fa-download"></i>
												</label>
											</div></td>
								<td>
							              <span ng-repeat="jvno1 in row.invoiceList" data-ng-click="print(jvno1.submittedPiaNo)" id="{{jvno1.submittedPiaNo}}" title="Print"
								                 class=" tool-tip-span font-blue " data-toggle="tooltip" title="Print"
								                  style="cursor: pointer; color: blue;">{{jvno1.submittedPiaNo}}</span>
				
						              </td>	
						              
						              <td>
							              <span ng-repeat="jvno1 in row.invoiceList" data-ng-click="print(jvno1.approvedPiaNo)" id="{{jvno1.approvedPiaNo}}" title="Print"
								                 class=" tool-tip-span font-blue " data-toggle="tooltip" title="Print"
								                  style="cursor: pointer; color: blue;">{{jvno1.approvedPiaNo}}</span>
				
						              </td>											
											<td> 
											<span ng-if="row.invoiceList[0].approvedPiaNo ==''">
											<i class="fa fa-share  text"
									            data-ng-click="approvePopupForAgencyMonitoring(row)"></i>
											</span>
											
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
             <div ng-if ="mdaAccounting.lRemittancePaidList.length > 0">
			<div class="panel-heading bold toggleBlock-currsor"
				ng-click="toggleBlock('remittanancePaid')">REMITTANCES PAID</div>

			<div class="table-responsive ">
				<table class="table table-striped b-t b-light toggleBlock-currsor"
					id="remittanancePaid">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting width_20">Description</th>
							<th class="sorting width_10">TC Amount</th>
							<th class="sorting width_15">BC Amount</th>
							<th class="width_7"></th>
						</tr>
					</thead>
					<tbody
						ng-repeat="(trIndex, row) in mdaAccounting.lRemittancePaidList">
						<tr>
							<td class="sorting ">{{row.remitPaiddescription}}</td>
							<td class="sorting ">{{row.remitPaidTCAmount| number:2}}</td>
							<td class="sorting ">{{row.remitPaidBCAmount| number:2}}</td>
						</tr>
					</tbody>
				</table>
			</div>


			<br>
			<!-- <div class="row">
				<div class="col-md-12">
					<div class="col-sm-12 col-md-4 ol-lg-4">
						<fieldset>

							<div class="form-group form-group-label-left">

								<label class="col-md-5 col-md-offset-1 control-label ">Total</label>
								<div class="col-md-4">
									<input type="text" class="form-control input-sm"
										style="margin-left: 307px"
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
									<input type="text" class="form-control input-sm"
										style="margin-left: 477px"
										ng-model="mdaAccounting.remittancePaidTotalBcAmount" disabled
										name="closingTcAmount">
								</div>

							</div>

						</fieldset>
					</div>
				</div>
			</div> -->
			<div class="col-md-12">
						<div class="col-md-1" style="margin-left: 345px;">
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
									style="width: 107px;margin-left: 124px;"
									ng-model="mdaAccounting.remittancePaidTotalBcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
				<br>

			<br>
         </div>


          <div ng-if ="mdaAccounting.lAgentsCollectionMade.length > 0">
			<div class="panel-heading bold toggleBlock-currsor"
				ng-click="toggleBlock('freightCostdiv')">FREIGHT COLLECTION
				MADE</div>
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer"
					id="freightCostdiv">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting width_35" st-sort="sailedDate">Description</th>
							<th class="sorting width_15" st-sort="amountLocal">TC Amount</th>
							<th class="sorting width_10" st-sort="amountUsd">BC Amount</th>
							<th class="width_7">Details</th>
							<th class="width_7">Status</th>
							<th class="width_7">Invoice No.</th>
							<th class="width_7">Action</th>
						</tr>
					</thead>
					<tbody
						ng-repeat="(trIndex, row) in mdaAccounting.lAgentsCollectionMade">
						<tr>
							<td class="sorting ">{{row.agentCollectionDescrption}}
								&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; [<span
								style="font-size: 12px;">Voucher Date From
									{{row.wkStartVoucherDate}} to {{row.wkEndVoucherDate}}</span>]
							</td>
							<td class="sorting ">{{row.agentTCCollectionAmount| number:2}}</td>
							<td class="sorting ">{{row.agentBCCollectionAmount| number:2}}</td>
							<td class="sorting "><div class="col-xs-3 pull-left">
									<label class="line-height-30 cursor-pointer"
										data-ng-click="showSplitPopup(row)"> <i
										class="fa fa-expand"></i>
									</label>
								</div></td>
								
							<td class="sorting ">{{row.acStatus}}</td>
						
						<td ng-if="mdaAccounting.userAgent =='False'">
							<span ng-if="row.acStatus=='Approved'"
							data-ng-click="printCreditNote(row.pcn) "
								id="{{row.pcn}}" title="Print"
								class=" tool-tip-span font-blue " data-toggle="tooltip" title="Print"
								style="cursor: pointer; color: blue;">{{row.pcn}}</span>

						 </td>
						<td ng-if="mdaAccounting.userAgent =='True'">
							<span ng-if="row.acStatus=='Approved'"
								id="{{row.pcn}}" title="Print"
								class=" tool-tip-span" data-toggle="tooltip" title="Print">{{row.pcn}}</span>

						 </td>
							
							<td class=" td-actions text-center"> <span ng-if="row.acStatus=='Pending' && mdaAccounting.userAgent =='False'"> 
									<i class="fa fa-share  text"
									data-ng-click="approveAC(row)"></i>
							 </span> </td>
						</tr>
					</tbody>

				</table>
			</div>

			<br>
			<!-- <div class="row">
				<div class="col-md-12">
					<div class="col-sm-12 col-md-4 ol-lg-4">
						<fieldset>

							<div class="form-group form-group-label-left">

								<label class="col-md-5 col-md-offset-1 control-label ">Total</label>
								<div class="col-md-4">
									<input type="text" class="form-control input-sm"
										style="margin-left: 307px"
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
									<input type="text" class="form-control input-sm"
										style="margin-left: 477px"
										ng-model="mdaAccounting.freightModeTotalBcAmount" disabled
										name="closingTcAmount">
								</div>

							</div>

						</fieldset>
					</div>
				</div>
			</div> -->
			
			<div class="col-md-12">
						<div class="col-md-1" style="margin-left: 353px;">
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
									style="width: 100px;margin-left: 93px;"
									ng-model="mdaAccounting.freightModeTotalBcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
				<br>

			<br>
       </div>

          <div ng-if ="mdaAccounting.lRemittanceReceivedList.length > 0">
			<div class="panel-heading bold toggleBlock-currsor"
				ng-click="toggleBlock('remittananceReceived')">REMITTANCES
				RECEIVED</div>

			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer"
					id="remittananceReceived">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting width_20">Description</th>
							<th class="sorting width_10">TC Amount</th>
							<th class="sorting width_15">BC Amount</th>
							<th class="width_7"></th>
						</tr>
					</thead>
					<tbody
						ng-repeat="(trIndex, row) in mdaAccounting.lRemittanceReceivedList">
						<tr>
							<td class="sorting ">{{row.remitReceiveddescription}}</td>
							<td class="sorting ">{{row.remitReceivedTCAmount| number:2}}</td>
							<td class="sorting ">{{row.remitReceivedBCAmount| number:2}}</td>
						</tr>
					</tbody>
				</table>
			</div>


			<br>
			<!-- <div class="row">
				<div class="col-md-12">
					<div class="col-sm-12 col-md-4 ol-lg-4">
						<fieldset>

							<div class="form-group form-group-label-left">

								<label class="col-md-5 col-md-offset-1 control-label ">Total</label>
								<div class="col-md-4">
									<input type="text" class="form-control input-sm"
										style="margin-left: 307px"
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
									<input type="text" class="form-control input-sm"
										style="margin-left: 477px"
										ng-model="mdaAccounting.remittanceReciTotalBcAmount" disabled
										name="closingTcAmount">
								</div>

							</div>

						</fieldset>
					</div>
				</div>
			</div> -->
			<div class="col-md-12">
						<div class="col-md-1" style="margin-left: 345px;">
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
									style="width: 100px;margin-left: 124px;"
									ng-model="mdaAccounting.remittanceReciTotalBcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>
				
				<br>

			<br>
         </div>

          <div ng-if ="mdaAccounting.lOtherCreditlist.length > 0">
			<div class="panel-heading bold toggleBlock-currsor"
				ng-click="toggleBlock('otherCredits')">OTHER CREDITS</div>
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer"
					id="otherCredits">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting width_35" st-sort="sailedDate">Description</th>
							<th class="sorting width_15">Exchange Rate</th>
							<th class="sorting width_15" st-sort="amountLocal">TC Amount</th>
							<th class="sorting width_15" st-sort="amountUsd">BC Amount</th>
							<th class="width_7">Status</th>
							<th class="width_7">Attachment</th>
							<th class="width_7">Invoice No</th>
							<th class="width_7">Action</th>
						</tr>
					</thead>
					<tbody ng-repeat="(trIndex, row) in mdaAccounting.lOtherCreditlist">
						<tr>
							<td class="sorting ">{{row.otherCreditsDescrption}}</td>
							<td class="sorting ">{{row.exchangeRate}}</td>
							<td class="sorting ">{{row.otherCreditsTCAmount| number:2}}</td>
							<td class="sorting ">{{row.otherCreditsBCAmount| number:2}}</td>
							
						<td class="sorting ">{{row.ocrStatus}}</td>
						<td style="text-align: center"
											ng-show="row.file!='' && row.file!=null"><a
											id="lnk" href="{{row.file}}"
											target="_blank" style="border-bottom-style: none;"> <img
												id="imgPhoto" ng-src="css/images/File.png">
										</a></td>
						<td ng-if="mdaAccounting.userAgent =='False'">
							<span ng-if="row.ocrStatus=='Approved'"
							data-ng-click="creditNote(row.ocrPcn) "
								id="{{row.ocrPcn}}" title="Print"
								class=" tool-tip-span font-blue " data-toggle="tooltip" title="Print"
								style="cursor: pointer; color: blue;">{{row.ocrPcn}}</span>

						 </td>
						
						<td ng-if="mdaAccounting.userAgent =='True'">
							<span ng-if="row.ocrStatus=='Approved'"
								id="{{row.ocrPcn}}" title="Print"
								class=" tool-tip-span" data-toggle="tooltip">{{row.ocrPcn}}</span>

						 </td>
						 
						 <td ng-if="(row.ocrPcn=='' || row.ocrPcn==null || row.ocrPcn==undefined) && (row.file=='' || row.file==null || row.file==undefined)"></td>
							
							<td class=" td-actions text-center"> <span ng-if="row.ocrStatus=='Pending' && mdaAccounting.userAgent =='False'   && !row.ocr==true"> 
									<i class="fa fa-share  text"
									data-ng-click="approveOCR(row,trIndex)"></i>
							 </span> </td>
						</tr>
					</tbody>

				</table>
			</div>

			<br>
			<!-- <div class="row">
				<div class="col-md-12">
					<div class="col-sm-12 col-md-4 ol-lg-4">
						<fieldset>

							<div class="form-group form-group-label-left">

								<label class="col-md-5 col-md-offset-1 control-label ">Total</label>
								<div class="col-md-4">
									<input type="text" class="form-control input-sm"
										style="margin-left: 307px"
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
									<input type="text" class="form-control input-sm"
										style="margin-left: 477px"
										ng-model="mdaAccounting.otherCreditTotalBcAmount" disabled
										name="closingTcAmount">
								</div>

							</div>

						</fieldset>
					</div>
				</div>
			</div> -->
			
			<div class="col-md-12">
						<div class="col-md-1" style="margin-left: 368px;">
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
									style="width: 100px;margin-left: 113px;"
									ng-model="mdaAccounting.otherCreditTotalBcAmount| number:2" readonly
									name="closingTcAmount" placeholder="0.0">
							</div>
					</div>

			<br> <br>
			<br>
			</div>
			
			
			<!-- ADDED BY SUGAND -->
			<div ng-if ="mdaAccounting.lOverDueFreightList.length > 0">
			<div class="panel-heading bold toggleBlock-currsor"
				ng-click="toggleBlock('remittananceReceived')">OVERDUE FREIGHT COLLECTION MADE
				</div>

			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer"
					id="remittananceReceived">
					<thead class="dataTables-Main-Head">
						<tr>
								<th class="sorting width_20" st-sort="claimNo">Voucher No</th>
								<th class="sorting width_20" st-sort="remitReceiveddescription">Description</th>
								<th class="sorting width_10" >Ex-Rate</th>
								<th class="sorting width_15" st-sort="amountLocal">TC Amount</th>
								<th class="sorting width_15" st-sort="amountUsd">BC Amount</th>
							</tr>
					</thead>
					<tbody
						ng-repeat="(trIndex, row) in mdaAccounting.lOverDueFreightList">
						<tr>
						<td class="sorting "> <a ng-click="printReceiptVoucherDiv(row.claimNo)" class="tool-tip-span font-blue"> {{row.claimNo}}</a></td>
							<td class="sorting ">{{row.remitReceiveddescription}}</td>
							<td class="sorting ">{{row.exchangeRate}}</td>
							<td class="sorting ">{{row.remitReceivedTCAmount| number:2}}</td>
							<td class="sorting ">{{row.remitReceivedBCAmount| number:2}}</td>
						</tr>
					</tbody>
				</table>
			</div>


			<br>
			<!-- <div class="row">
				<div class="col-md-12">
					<div class="col-sm-12 col-md-4 ol-lg-4">
						<fieldset>

							<div class="form-group form-group-label-left">

								<label class="col-md-5 col-md-offset-1 control-label ">Total</label>
								<div class="col-md-4">
									<input type="text" class="form-control input-sm"
										style="margin-left: 307px"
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
									<input type="text" class="form-control input-sm"
										style="margin-left: 477px"
										ng-model="mdaAccounting.remittanceReciTotalBcAmount" disabled
										name="closingTcAmount">
								</div>

							</div>

						</fieldset>
					</div>
				</div>
			</div> -->
			<div class="col-md-12">
						<div class="col-md-1" style="margin-left: 345px;">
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
									style="width: 100px;margin-left: 124px;"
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
								<th class="sorting width_20" st-sort="narration">Narration</th>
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
											name="exchangeRate" placeholder="0.0"  readonly>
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
								<input type="text" class="form-control input-sm" style="width: 120px;margin-left: -326px;"
									ng-model="mdaAccounting.exgAmount| number:2" disabled
									name="exgAmount">
							</div>
						</div>
						<div class="col-md-1" >
							
							<div >
								<input type="text" class="form-control input-sm" style="width: 120px;margin-left: -761px;"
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
								<label style="margin-left: -73px;">Closing Tc Amount</label>
								
							</div>
							<div class="col-md-2" >
								
								<div >
									<input type="text" class="form-control input-sm" style="width: 120px;margin-left: -157px;"
										ng-model="mdaAccounting.closingTcAmount| number:2" disabled
										name="closingTcAmount">
								</div>
							</div>
							<div class="col-md-2" >
								<label style="margin-left: -237px;">Closing Bc Amount</label>
								
							</div>
							<div class="col-md-2" >
								
								<div >
									<input type="text" class="form-control input-sm" style="width: 120px;margin-left: -326px;"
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
						<a id="MDAExport" style="display: none" href="filePath/MDA_{{mdaAccounting.supplierName.replace('/','_')}}_{{mdaAccounting.monthOfYear}}_{{companyName}}.xls"
							download="MDA_{{mdaAccounting.supplierName.replace('/','_')}}_{{mdaAccounting.monthOfYear}}_{{companyName}}.xls"></a> 
							<a id="AMFExport" style="display: none" href="amfPath/AgencyMonitoringFee.xls"
							download="AgencyMonitoringFee.xls"></a>
							<span>
						<a id="UnAllocatedExport" style="display: none" href="filePath/UnAllocatedEntries.xls"
							download="UnAllocatedEntries.xls"></a> <span>
							<button class="btn btn-danger " type="button" ng-click="back()">
								<i class="fa fa-arrow-left"></i>&nbsp; Back
							</button>
						</span> <span>
							<button class="btn btn-danger " type="button" ng-click="cancel()">
								<i class="fa "></i>&nbsp; Cancel
							</button>
						</span> 
						<!-- <span>
							<button class="btn btn-success " type="button"
								ng-click="exportExcel()">
								<i class="fa fa-export"></i>&nbsp; Export Excel
							</button>
						</span> --> 
						<span>
						
						   <button class="btn btn-success " type="button" 
						       ng-if="status=='P' && submitStatus=='Submitted' && (userCode=='E108' || userCode=='E578' || userCode=='E956' || userCode=='M001' || userCode=='E1252')"
								ng-click="approveMDAForBinu(mdaAccounting)"ng-disabled="isApprovingMda">
								<i class="fa fa-export"></i>&nbsp;Approve
							</button>
						
							<button class="btn btn-success " type="button"
							    ng-if="status=='P' && submitStatus=='Submitted' && (userCode!='E108' && userCode!='E578' && userCode=!'E956' && userCode!='M001' && userCode!='E1142' && userCode!='E1252')"
								ng-click="approveMDA(mdaAccounting)">
								<i class="fa fa-export"></i>&nbsp;Approve
							</button>
							
							
							<button class="btn btn-success " type="button"
							    ng-if="status=='P' && submitStatus=='Submitted' && (userCode=='E1142')"
								ng-click="approveMDA(mdaAccounting)">
								<i class="fa fa-export"></i>&nbsp;Approve
							</button>
							
							<button class="btn btn-success " type="button" ng-if="submitStatus=='Submitted'"
								ng-click="exportExcelnew()"ng-disabled="isExportingMsa">
								<i class="fa fa-export"></i>&nbsp;Export MSA Statement
							</button>
							
							<button class="btn btn-success " type="button" ng-if="submitStatus=='Submitted'"
								ng-click="exportExcelnewForUnAllocated()"ng-disabled="isExportingUnallocated">
								<i class="fa fa-export"></i>&nbsp;Un Allocated Entries List
							</button>
							
							
						</span>
					</div>
				</div>
			</div>
			<!-- /panel-body -->
		</div>
	</div>
</div>


<script type="text/ng-template" id="claimApproval">  
 
<div class="wrapper-md" style="height:200px;">
  <div class="panel-body padding-0">
	<legend>Claim Approval</legend>
    <div class="row">
     	<div class="col-sm-12 col-md-12 col-lg-12 ">
			<label class="col-md-5 control-label line-height-30 text-right">Account Head<span style="color:red;"> *</span></label>
			<div class="col-md-5">
			<selectivity list="accountList"
									property="mdaAccounting.description" id="description"
									object="account" ng-model="mdaAccounting.description"
									name="accountHeadCode"></selectivity>

			</div>   
   		 </div>
<div ng-if="view">
		<div class="row">
     	<div class="col-sm-12 col-md-12 col-lg-12 ">
			<label class="col-md-5 control-label line-height-30 text-right">Sub Account Head<span style="color:red;"> *</span></label>
			<div class="col-md-5">
			<selectivity list="subAccountCodeList"
									property="mdaAccounting.subaccountHeadCode" id="subaccountHeadCode"
									object="account" ng-model="mdaAccounting.subaccountHeadCode"
									name="subaccountHeadCode"></selectivity>




			</div>   
   		 </div>
		</div>

<div class="row">
     	<div class="col-sm-12 col-md-12 col-lg-12 ">
			<label class="col-md-5 control-label line-height-30 text-right">Currency<span style="color:red;"> *</span></label>
			<div class="col-md-5">
			<selectivity list="currencyList" property="mdaAccounting.currency"
														id="currency" object="vendorCurrencyCode"
														name="vendorCurrencyCode"
														friendly-name="vendorCurrencyCode"
														ng-model="mdaAccounting.vendorCurrencyCode" property="mdaAccounting.vendorCurrencyCode"
													 disabled="true"></selectivity>




			</div>   
   		 </div>
		</div>

<div class="row">
     	<div class="col-sm-12 col-md-12 col-lg-12 ">
			<label class="col-md-5 control-label line-height-30 text-right">Exchange Rate<span style="color:red;"> *</span></label>
			<div class="col-md-5">
			<input type="text" class="form-control input-sm text-right"
														id="exchangeRate" ng-model="mdaAccounting.exgRate"
														ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
														name="exgRate"
														friendly-name="Exchange Rate" disabled="true">




			</div>   
   		 </div>
		</div>

	


	</div>
<div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Date<span style="color:red;"> *</span></label>
		<div class="col-md-4">
			<div class="input-group input-append date" id="invoiceApprovedDate">
				<input type="text" class="form-control input-sm" name="approveDate" id="approvedDate"
				ng-model="mdaAccounting.approveDate" placeholder='dd/mm/yyyy' />
				<span class="input-group-addon add-on">
				<span class="glyphicon glyphicon-calendar"></span>
				</span>
		    </div>
		</div>   
    </div>

<div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Narration</label>
<div class="col-md-4">
		   <input type="text" class="form-control input-sm" name="narrat" id="narrat"
				ng-model="mdaAccounting.narrat">
</div>
    </div>


		
            <button class="btn btn-info" type="button" id="approveBtn" style="margin-left: 350px;" ng-click="confirmDialog()">OK</button>
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
  </div>
 </div>




  </script>
  
<script type="text/ng-template" id="approvalAC">  
 
<div class="wrapper-md" style="height:200px;">
  <div class="panel-body padding-0">
	<legend>Freight Collection Approval</legend>
    <div class="row">
     	
	<div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Date<span style="color:red;"> *</span></label>
		<div class="col-md-4">
			<div class="input-group input-append date" id="invoiceApprovedDate">
				<input type="text" class="form-control input-sm" name="approveDate" id="approvedDate"
				ng-model="mdaAccounting.approveDate" placeholder='dd/mm/yyyy' />
				<span class="input-group-addon add-on">
				<span class="glyphicon glyphicon-calendar"></span>
				</span>
		    </div>
		</div>   
    </div>
	</div>


		
   <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">        
          <div class="form-actions m-b-none">          
            <button class="btn btn-info" type="button" id="approveBtn" ng-click="confirmDialogAC()">OK</button>
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
          </div>
        </div>
    </div>
  </div>
 </div>

  </script>
  
  

<script type="text/ng-template" id="ocrApproval">  
 
<div class="wrapper-md" style="height:230px;">
  <div class="panel-body padding-0">
	<legend>Other Credit Approval</legend>
    <div class="row">
     	<div class="col-sm-12 col-md-12 col-lg-12 ">
			<label class="col-md-5 control-label line-height-30 text-right">Account Head<span style="color:red;"> *</span></label>
			<div class="col-md-5">
			<selectivity list="accountList"
									property="mdaAccounting.description" id="description"
									object="account" ng-model="mdaAccounting.description"
									name="accountHeadCode"></selectivity>

			</div>   
   		 </div>
<div ng-if="view">
		<div class="row">
     	<div class="col-sm-12 col-md-12 col-lg-12 ">
			<label class="col-md-5 control-label line-height-30 text-right">Sub Account Head<span style="color:red;"> *</span></label>
			<div class="col-md-5">
			<selectivity list="subAccountCodeList"
									property="mdaAccounting.subaccountHeadCode" id="subaccountHeadCode"
									object="account" ng-model="mdaAccounting.subaccountHeadCode"
									name="subaccountHeadCode"></selectivity>

			</div>   
   		 </div>
		</div>

	


	</div>
<div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Date<span style="color:red;"> *</span></label>
		<div class="col-md-4">
			<div class="input-group input-append date" id="invoiceApprovedDate">
				<input type="text" class="form-control input-sm" name="approveDate" id="approvedDate"
				ng-model="mdaAccounting.approveDate" placeholder='dd/mm/yyyy' />
				<span class="input-group-addon add-on">
				<span class="glyphicon glyphicon-calendar"></span>
				</span>
		    </div>
		</div>   
    </div>

<div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Voyage<span style="color:red;"> *</span></label>
		<div class="col-md-4">
			<selectivity list="voyageList"
									property="mdaAccounting.voyageNo" id="voyageNo"
									object="account" ng-model="mdaAccounting.voyageNo"
									name="accountHeadCode"></selectivity>
		</div>   
    </div>

<div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Narration</label>
		<div class="col-md-4">
			<textarea id="narration" ng-model="mdaAccounting.narration" name="narration" friendly-name="narration" validation="required" 
			        class="custom-scroll width_100" rows="1"></textarea>
		</div>   
    </div>
			
            <button class="btn btn-info" align="right" type="button" id="approveBtn" ng-click="confirmDialogOCR()" style="margin-left: 325px;">OK</button>
      		<button class="btn btn-danger" align="right" ng-click="closeDialog()" >Cancel</button>           
          
  </div>
 </div>




  </script>
  
<!-- ADDED BY SUGAND -->
<script type="text/ng-template" id="GIApproval">  
 
<div class="wrapper-md" style="height:300px;">
  <div class="panel-body padding-0">
	<legend>Other Debits Approval</legend>
    <div class="row">
     	<div class="col-sm-12 col-md-12 col-lg-12 ">
			<label class="col-md-5 control-label line-height-30 text-right">Account Head<span style="color:red;"> *</span></label>
			<div class="col-md-5">
			<selectivity list="accountList"
									property="mdaAccounting.description" id="description"
									object="account" ng-model="mdaAccounting.description"
									name="accountHeadCode"></selectivity>

			</div>   
   		 </div>
<div ng-if="view">
		<div class="row">
     	<div class="col-sm-12 col-md-12 col-lg-12 ">
			<label class="col-md-5 control-label line-height-30 text-right">Sub Account Head<span style="color:red;"> *</span></label>
			<div class="col-md-5">
			<selectivity list="subAccountCodeList"
									property="mdaAccounting.subaccountHeadCode" id="subaccountHeadCode"
									object="account" ng-model="mdaAccounting.subaccountHeadCode"
									name="subaccountHeadCode"></selectivity>

			</div>   
   		 </div>
		</div>

	<div class="row">
     	<div class="col-sm-12 col-md-12 col-lg-12 ">
			<label class="col-md-5 control-label line-height-30 text-right">Currency<span style="color:red;"> *</span></label>
			<div class="col-md-5">
			<selectivity list="currencyList" 
														id="vendorCurrencyCod" object="vendorCurrencyCode"
														name="vendorCurrencyCode"
														friendly-name="vendorCurrencyCode"
														ng-model="mdaAccounting.vendorCurrencyCode" property="mdaAccounting.vendorCurrencyCode"
													 disabled="true"></selectivity>




			</div>   
   		 </div>
		</div>

<div class="row">
     	<div class="col-sm-12 col-md-12 col-lg-12 ">
			<label class="col-md-5 control-label line-height-30 text-right">Exchange Rate<span style="color:red;"> *</span></label>
			<div class="col-md-5">
			<input type="text" class="form-control input-sm text-left"
														id="exgRate" ng-model="mdaAccounting.exgRate"
														ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
														name="exgRate" ng-blur="amountCalculationexchange(mdaAccounting.exgRate)"
														friendly-name="Exchange Rate" >




			</div>   
   		 </div>
		</div>


	</div>
<div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Date<span style="color:red;"> *</span></label>
		<div class="col-md-4">
			<div class="input-group input-append date" id="invoiceApprovedDate">
				<input type="text" class="form-control input-sm" name="approveDate" id="approvedDate"
				ng-model="mdaAccounting.approveDate" placeholder='dd/mm/yyyy' />
				<span class="input-group-addon add-on">
				<span class="glyphicon glyphicon-calendar"></span>
				</span>
		    </div>
		</div>   
    </div>

<div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Narration</label>
<div class="col-md-4">
		   <input type="text" class="form-control input-sm" name="narrat" id="narrat"
				ng-model="mdaAccounting.narrat">
</div>
    </div>


		
            <button class="btn btn-info" type="button" id="approveBtn" style="margin-left: 350px;" ng-click="confirmODDialog()">Approve</button>
      		<button class="btn btn-warning" ng-click="rejectOD()">Reject</button>           
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
  </div>
 </div>




  </script>
  
<!-- END -->
  
  
  
<!--  ADDED BY SUGAND -->

<script type="text/ng-template" id="ocrApprovalNew">  
 
<div class="wrapper-md" style="height:400px;">
  <div class="panel-body padding-0">
	<legend>Other Credit Approval</legend>
    <div class="row">
     	<div class="col-sm-12 col-md-12 col-lg-12 ">
			<label class="col-md-5 control-label line-height-30 text-right">Account Head<span style="color:red;"> *</span></label>
			<div class="col-md-5">
			<selectivity list="accountList"
									property="mdaAccounting.description" id="description"
									object="account" ng-model="mdaAccounting.description"
									name="accountHeadCode"></selectivity>

			</div>   
   		 </div>
<div ng-if="view">
		<div class="row">
     	<div class="col-sm-12 col-md-12 col-lg-12 ">
			<label class="col-md-5 control-label line-height-30 text-right">Sub Account Head<span style="color:red;"> *</span></label>
			<div class="col-md-5">
			<selectivity list="subAccountCodeList"
									property="mdaAccounting.subaccountHeadCode" id="subaccountHeadCode"
									object="account" ng-model="mdaAccounting.subaccountHeadCode"
									name="subaccountHeadCode"></selectivity>

			</div>   
   		 </div>
		</div>

	


	</div>
<div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Date<span style="color:red;"> *</span></label>
		<div class="col-md-4">
			<div class="input-group input-append date" id="invoiceApprovedDate">
				<input type="text" class="form-control input-sm" name="approveDate" id="approvedDate"
				ng-model="mdaAccounting.approveDate" placeholder='dd/mm/yyyy' />
				<span class="input-group-addon add-on">
				<span class="glyphicon glyphicon-calendar"></span>
				</span>
		    </div>
		</div>   
    </div>


<!-- ADDED BY SUGAND -->
<!--<div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Voyage<span style="color:red;"> *</span></label>
		<div class="col-md-4">
			

<select id="voyageNo" multiple="multiple" name="voyageNo"
										ng-model="mdaAccounting.voyageNo"
										ng-options="option.id for option in voyageList"
										data-dropdownmultiselect ng-change="clearSequence()">
										<option data-ng-repeat="option in voyageList"
											value="{{getOptionId(option)}}"
											data-ng-bind-template="{{option.id}}"></option>
									</select>

		</div>   
    </div>-->

<div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Narration</label>
		<div class="col-md-4">
			<textarea id="narration" ng-model="mdaAccounting.narration" name="narration" friendly-name="narration" validation="required" 
			        class="custom-scroll width_100" rows="1"></textarea>
		</div>   
    </div>



<div class="col-sm-12 col-md-12 col-lg-12 ">
<table class="table table-striped b-t b-light">
								<thead>
									<tr>
<th colspan=1 class="width_1"></th>
										
										<th colspan=1 class=" width_8 text-center"> Voyage <span
											style="color: red;">*</span></th>
										<th colspan=1 class=" width_8 text-center">TC Amount<span
											style="color: red;">*</span></th>
										<th colspan=1 class=" width_8 text-center">BC Amount<span
											style="color: red;">*</span></th>
									</tr>
								</thead>
								<tbody
									ng-repeat="(trIndex, row) in voyageamountrows"
									>
									<tr>

<td><label class="i-checks m-b-none"> <input
												type="checkbox" ng-model="row.select"><i></i></label></td>
										

<td>
											<div class="row">
												<div class="col-xs-12">
										
									<selectivity list="voyageList"
property="row.voyageNo"
									 id="voyageNo{{trIndex}}"
									 ng-model="row.voyageNo"
									name="voyageNo{{trIndex}}" friendly-name="{{ 'Row' + $index + '(Voyage No)'}}"></selectivity>

</div>
</div>
</td>

									<td>
											<div class="row">
												<div class="col-xs-12">
													<input type="text" class="form-control input-sm"
														id="tcAmount{{trIndex}}" ng-model="row.otherCreditsTCAmount"
														name="tcAmount" validation="required"
														friendly-name="{{ 'Row' + $index + '(TC Amount)'}}">
												</div>
											</div>
										</td>
										

										<td>
											<div class="row">
												<div class="col-xs-12">
													<input type="text" class="form-control input-sm"
														id="bcAmount{{trIndex}}" ng-model="row.otherCreditsBCAmount"
														name="bcAmount" validation="required"
														friendly-name="{{ 'Row' + $index + '(BC Amount)'}}">
												</div>
											</div>
										</td>
										

									</tr>
									</tbody>
									</table>
</div>
<div class="padding-right-5">
								<div class="col-md-4">
									<button
										ng-click="addRow(voyageamountrows)"
										class="btn btn-sm btn-info" tooltip="Add Row" type="button">
										<i class="fa fa-plus"></i>
									</button>
									<button
										ng-click="removeRow(voyageamountrows)"
										class="btn btn-sm btn-danger" type="button" tooltip="Delete">
										<i class="fa  fa-trash-o"></i>
									</button>
								</div>
								</div>			
            <button class="btn btn-info" align="right" type="button" id="approveBtn" ng-click="confirmDialogOCRNew()" style="margin-left: 325px;">OK</button>
      		<button class="btn btn-danger" align="right" ng-click="closeDialog()" >Cancel</button>           
          
  </div>
 </div>




  </script>
  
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

<!-- END -->