<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<script src="js/vendor/signaturepad/jquery.signaturepad.js"></script>
<style>
.ngdialog {
	z-index: 0 !important;
}
</style>
 
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
	<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body"  id="generatePdf">
	   		<form name="creditNoteForm" class="form-horizontal" novalidate>
			    <div class="row book-widget-row" >
			     	<div class="col-sm-12">
				    	<div class="col-sm-4">
					     	<div class="form-group ">
						        <label class="col-md-5 control-label bold">CreditNote Number </label>
						        <div class="col-md-7">
							     	<!-- <input type="text" class="form-control input-sm" 
												ng-model="creditnoteAcctData.accountName" id="accountName" readonly /> -->
									<label class="form-label-control" ng-bind="creditnoteAcctData.creditNoteCode"></label>				
						        </div>
					       	</div>
					     	<div class="form-group ">
						        <label class="col-md-5 control-label bold">Supplier </label>
						        <div class="col-md-7">
							     	<!-- <input type="text" class="form-control input-sm" 
												ng-model="creditnoteAcctData.accountName" id="accountName" readonly /> -->
									<label class="form-label-control" ng-bind="creditnoteAcctData.accountName"></label>				
						        </div>
					       	</div>
					      	<div class="form-group">
						        <label class="col-md-5 control-label bold">Invoice Number</label>
						        <div class="col-md-7 ">
						        <label class="form-label-control" ng-bind="creditnoteAcctData.invoiceno"></label>
							         	<!-- <input type="text" class="form-control input-sm" 
												ng-model="creditnoteAcctData.invoiceNo" name="Date" id="creditNoteNo" readonly> -->
						        </div>
					       	</div>

							<div class="form-group" ng-if="creditnoteAcctData.countcheck=='YES'">
								<label class="control-label col-md-6 bold">Attached
									Files</label>
								<div class="col-md-6"
									ng-repeat="($index,filelist) in creditnoteAcctData.fileList">
									<a id="tbnewExport{{$index}}" style="display: none"
										href="quotationfilePath/{{creditnoteAcctData.creditNoteCode}}/{{filelist.filename}}"
										download="{{filelist.filename}}"></a> {{$index+1}} ) <a
										href="quotationfilePath/{{creditnoteAcctData.creditNoteCode}}/{{filelist.filename}}"
										download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>

								</div>
							</div>

							<div class="form-group"
								ng-if="creditnoteAcctData.countcheck=='NO'">
								<label class="col-md-5 control-label">File Upload <span
									style="color: red;"> * </span></label>
								<div class="col-md-7">
									<div class="input-group">
										<input type="file" class="form-control btn-primary"
											name="excelfile" ng-model="excelfile"
											onchange="angular.element(this).scope().uploadFile(this)" />

										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="adduploadfiles()" data-toggle="tooltip"
												title="Add File" form-name="creditNoteForm">
												<i class="fa fa-plus"></i>
											</button>
										</span>
									</div>
								</div>
							</div>

							<div class="col-sm-12 col-md-12 col-lg-12c"
								ng-if="creditnoteAcctData.countcheck=='NO'">
								<div class=""
									ng-repeat="(tIndex, filelist) in creditnoteAcctData.fileList">
									{{tIndex+1}} ) <a style="color: green">
										{{filelist.filename}}</a>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
									<button class="btn btn-default input-sm" type="button"
										ng-click="deleteuploadfiles(filelist.filename)"
										data-toggle="tooltip" title="Delete file">
										<i class="fa fa-trash" style="font-size: 24px; color: red"></i>
									</button>

								</div>
							</div>

							<!-- <div class="form-group ">
								<label class="col-md-5 control-label bold">Voayge  </label>
								<div class="col-md-7">
								<input type="text" class="form-control input-sm"
										id="voyageId" name="voyageId"
										data-ng-model="creditnoteAcctData.voyageId" required
										readonly />
								</div>
							</div> -->
				    	</div>
				    	
					    <div class="col-sm-4">
					    	<div class="form-group">
						        <label class="col-md-5 control-label bold">Credit Note Date</label>
						        <div class="col-md-7">
									<div class="input-group input-append date" id="cn_date" >
										<!-- <input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
												ng-model="creditnoteAcctData.creditNoteDate" name="Date" id="creditNoteDate" readonly /> -->
										 <label class="form-label-control" ng-bind="creditnoteAcctData.creditNoteDate"></label>
									 </div>
								</div>
					     	</div>
					     	<div class="form-group ">
						        <label class="col-md-5 control-label bold">Currency</label>
						        <div class="col-md-7">
						        	<!-- <input type="text" class="form-control input-sm" id="currencyCode" name="currencyCode"
						        	ng-model="creditnoteAcctData.currencyCode"  required  readonly/> -->
						           <label class="form-label-control" ng-bind="creditnoteAcctData.currencyCode"></label>
						        </div>
					       	</div>
					       	<div class="form-group">
						        <label class="col-md-5 control-label bold">Exchange Rate</label>
						        <div class="col-md-7">
						         	<!-- <input type="text" class="form-control input-sm" id="exgRate" name="exgRate"
						         	ng-model="creditnoteAcctData.exgRate" required  readonly/> -->
						           <label class="form-label-control" ng-bind="creditnoteAcctData.exgRate"></label>
						        </div>
					       </div>
					       <div class="form-group">
										<label class="col-md-5 control-label bold"> BC Amount
										</label>
										<div class="col-md-7">
											<!-- <input type="text" class="form-control input-sm" ng-model="creditnoteAcctData.bcAmount"
												name="Amount" readonly> -->
										  <label class="form-label-control" ng-bind="creditnoteAcctData.bcAmount  | number:3"></label>
										</div>
									</div>
				
					    </div>
				    <div class="col-sm-4">
				    	<div class="form-group">
					        <label class="col-md-5 control-label bold">Company</label>
					        <div class="col-md-7">
					         <label class="form-label-control" ng-bind="creditnoteAcctData.companyCode"></label>
			                    <!-- <input type="hidden" class="form-control" id="companyCode" name="companyCode" data-ng-model="creditnoteAcctData.companyCode" />
					         	<input type="text" class="form-control input-sm" id="company" name="company" data-ng-model="creditnoteAcctData.company" readonly /> -->
					        </div>
				       </div>
				       <div class="form-group">
					        <label class="col-md-5 control-label bold">Narration</label>
					        <div class="col-md-7">
					         <label class="form-label-control" ng-bind="creditnoteAcctData.narration"></label> 
					         	<!-- <input type="text" class="form-control input-sm" id="narration" name="narration" data-ng-model="creditnoteAcctData.narration" required  readonly/> -->
					        </div>
				       </div>

							<div class="form-group">
								<label class="col-md-5 control-label bold">Credit Note Number
								</label>
								<div class="col-md-7">
								 <label class="form-label-control" ng-bind="creditnoteAcctData.creditNoteNo"></label>
									<!-- <input type="text" class="form-control input-sm"
										id="creditNoteNo" name="creditNoteNo"
										data-ng-model="creditnoteAcctData.creditNoteNo" required
										readonly /> -->
								</div>
							</div>
							   	<div class="form-group">
					<label class="col-md-5 control-label bold"> TC Amount
						
					</label>
					<div class="col-md-7">
					 <label class="form-label-control" ng-bind="creditnoteAcctData.tcAmount  | number:3"></label>
						<!-- <input type="text" class="form-control input-sm" ng-model="creditnoteAcctData.tcAmount"
							name="TC Amount" readonly
							> -->
					</div>
				</div>
						</div>
							
					</div>
			   </div> <!-- /row -->
			    <div class="table-responsive clear">
			      <table class="table table-striped b-t b-light">
			        <thead>
			          <tr>
			            <th colspan=1 class="width_13 text-center">Account Head</th>
			            <th colspan=1 class="width_10 text-center">Sub Account</th>
			            <th colspan=1 class="width_10 text-center">Narration</th>
			             <th colspan=1 class="width_10 text-center">Company</th>
			             <th colspan=1 class="width_10 text-center">Currency</th>
			             <th colspan=1 class="width_10 text-center">Exchange Rate</th>
			            <th colspan=1 class=" width_10 text-center">TC Amt ({{creditnoteAcctData.currencyCode}})</th>
			            <th colspan=1 class="width_10 text-center">BC Amt ({{creditnoteAcctData.companyCurrency}})</th>
			            <th colspan=1 class="width_1"></th>
			          </tr>
			        </thead>
			        <tbody ng-repeat="(trIndex, row) in creditnoteAcctData.credittables" ng-controller="tableViewCtrl">
			        	<tr>
				            <td>
				            	<div class="row">
				            		<div class="col-xs-12">
				            			<!-- <input type="text" class="form-control input-sm" id="accountHeadCode{{trIndex}}" name="accountHeadCode" data-ng-model="row.accountHeadName" readonly/> -->
				            			<!-- <select list="crdtlAcctHeadList" ng-model="row.crdtlAccountHead" ng-options="accthead.accountHeadCode as accthead.accountHeadCode for accthead in crdtlAcctHeadList" id="accountHeadCode{{trIndex}}" disabled>
					              		 <option value="">select</option>
					              		</select> -->
					              		 <label class="col-md-7 " ng-bind="row.accountHeadName"></label>
				        			</div>
				        		</div>
				        	</td>
				        	<td>
								<div class="row">
				            		<div class="col-xs-12">
				            		
				            			<!-- <input type="text" class="form-control input-sm" id="subAcctName{{$trIndex}}" name="narration" ng-model="row.subAcctName" required  readonly/> -->
				            		<!-- <select  list ="dtlSubAcctList" ng-model="row.subAcctCode" ng-options="subacthead.subAcctCode as subacthead.subAcctCode for subacthead in dtlSubAcctList" id="subAcctCode{{$trIndex}}" disabled>
				            		  <option value="">select</option>
				            		</select> -->
				            		 <label class="form-label-control" ng-bind="row.subAcctName"></label>
				            		</div>
				        		</div>
			           		</td>
				          	<td class="width_10">
				          		<div class="row" >
				            		<div class="col-xs-12">
				         	  			<!-- <input type="text" class="form-control input-sm" name="narration" data-ng-model="row.narration" required readonly/> -->
				         	  			<label class="form-label-control" ng-bind="row.narration"></label>
				              		</div>
				              	</div>
				            </td>
				             <td class="width_10">
				          		<div class="row" >
				            		<div class="col-xs-12">
				         	  			<!-- <input type="text" class="form-control input-sm" name="company_id_dtl" data-ng-model="row.company_id_dtl" required readonly/> -->
				         	  			 <label class="form-label-control" ng-bind="row.company_id_dtl"></label>
				              		</div>
				              	</div>
				            </td>
				            <td align="right">
				            	<div class="row" >
				            		<div class="col-xs-12">
				         	  			<!-- <input type="text" class="form-control input-sm text-center" name="currency" data-ng-model="row.currencyCode"
				         	  			readonly/> -->
				         	  			 <label class="form-label-control" ng-bind="row.currencyCode"></label>
				              		</div>
				              	</div>
				            </td>
				             <td align="right">
				            	<div class="row" >
				            		<div class="col-xs-12">
				         	  			<!-- <input type="text" class="form-control input-sm text-right" name="exchangeRate" data-ng-model="row.exchangeRate"
				         	  			readonly/> -->
				         	  			 <label class="form-label-control" ng-bind="row.exchangeRate"></label>
				              		</div>
				              	</div>
				            </td>
				            <td align="right">
				            	<div class="row" >
				            		<div class="col-xs-12">
				         	  			<!-- <input type="text" class="form-control input-sm text-right" name="tcamount" data-ng-model="row.tcamount"
				         	  			ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" ng-keyup="amountCalculation(row.tcamount,trIndex,row)" required  readonly/> -->
				         	  			 <label class="form-label-control" ng-bind="row.tcAmount  | number:3"></label>
				              		</div>
				              	</div>
				            </td>
				            <td align="right">
					           	<div class="row">
					           		<div class="col-xs-12">
					        	  	<!-- <input type="text" class="form-control input-sm text-right" name="bcamount" data-ng-model="row.bcamount" required readonly/> -->
					        	  	 <label class="form-label-control" ng-bind="row.bcAmount  | number:3"></label>
					             	</div>
					            </div>
				            </td>
			     		</tr>     		
			     		 <tr>
				        	<td colspan="12">
					        	<div class="col-sm-12">
					        	
					        	<div class="col-sm-2 padding-top-5" ng-if="row.isVoyage">
									<label class="col-md-5 control-label bold"> Voyage
									</label>
									<div class="col-md-7">
										
										  <!-- <input type="text" class="form-control input-sm" name="voyageCode" ng-model="row.voyageCode" id="voyageCode{{trIndex}}" required readonly/> -->  
										<label ng-bind="row.voyageCode1"></label>
									<!-- <select  list ="voyageList" ng-model="row.voyageCode" ng-options="voyage.voyageCode as voyage.voyageCode for voyage in voyageList" id="voyageCode{{trIndex}}" disabled>
				            		  <option value="">select</option>
				            			</select> -->
									 </div>
								</div>
					        	<div class="col-sm-2 padding-top-5" ng-if="row.isVessel">
									<label class="col-md-5 control-label bold"> Vessel
										
									</label>
									<div class="col-md-7">
										
										<!-- <input type="text" class="form-control input-sm" name="vesselCode" ng-model="row.vesselCode" id="vesselCode{{trIndex}}" required readonly/> -->
										<label ng-bind="row.vesselName"></label>
										<!-- <select  list ="vesselList" ng-model="row.vesselCode" ng-options="vessel.vesselCode as vessel.vesselCode for vessel in vesselList" id="vesselCode{{trIndex}}" disabled>
				            		  	<option value="">select</option>
				            			</select> -->
									</div>
								</div>
								<div class="col-sm-2 padding-top-5" ng-if="row.isService">
									<label class="col-md-5 control-label bold"> Service
										
									</label>
									<div class="col-md-7">
									
										<!-- <input type="text" class="form-control input-sm" name="sectorCode" ng-model="row.sectorCode" id="sectorCode{{trIndex}}" required readonly/> -->
										<label ng-bind="row.sectorName"></label>
										<!-- <select  list ="sectorList" ng-model="row.sectorCode" ng-options="sector.sectorCode as sector.sectorCode for sector in sectorList" id="sectorCode{{trIndex}}" disabled>
				            		  	<option value="">select</option>
				            			</select> -->
								    </div>
								</div>
								<div class="col-sm-2 padding-top-5" ng-if="row.isEmployee">
									<label class="col-md-5 control-label bold"> Employee
										
									</label>
									<div class="col-md-7">
									
									 <label class="form-label-control" ng-bind="row.employeeCode"></label>
									
											<!-- <input type="text" class="form-control input-sm" name="employeeCode" ng-model="row.employeeCode" id="employeeCode{{trIndex}}" required readonly/> -->
											
										<!-- <select  list ="employeeList" ng-model="row.employeeCode" ng-options="employee.employeeCode as employee.employeeCode for employee in employeeList" id="employeeCode{{trIndex}}" disabled>
				            		  	<option value="">select</option>
				            			</select> -->
									 </div>
								</div>
								<div class="col-sm-2 padding-top-5" ng-if="row.isPort">
									<label class="col-md-5 control-label bold"> Port
										
									</label>
									<div class="col-md-7">
									
									 <label class="form-label-control" ng-bind="row.portCode"></label>
											<!-- <input type="text" class="form-control input-sm" name="portCode"  ng-model="row.portCode" id="portCode{{trIndex}}" required readonly/> -->
										<!-- <select  list ="portList" ng-model="row.portCode" ng-options="port.portCode as port.portCode for port in portList" id="portCode{{trIndex}}" disabled>
				            		  	<option value="">select</option>
				            			</select> -->
									</div>
								</div>
								
								<div class="col-sm-2 padding-top-5" ng-if="row.isPortSequence">
									<label class="col-md-5 control-label bold"> Port.Seq
									</label>
									<div class="col-md-7">
									 <label class="form-label-control" ng-bind="row.portSequence"></label>
								          <!-- <input type="text" class="form-control input-sm"  id="PortSequence{{trIndex}}" ng-model="row.portSequence" name="PortSequence"/> -->
								     </div>
								</div>
								
								<div class="col-sm-2 padding-top-5" ng-if="row.isDepartment">
									<label class="col-md-5 control-label bold"> Department
										
									</label>
									<div class="col-md-7">
									 <label class="form-label-control" ng-bind="row.departmentCode"></label>
										<!-- <input type="text" class="form-control input-sm" name="departmentCode"  ng-model="row.departmentCode" id="departmentCode{{trIndex}}" required readonly/> -->
										<!-- <select  list ="departmentList" ng-model="row.departmentCode" ng-options="department.departmentCode as department.departmentCode for department in departmentList" id="departmentCode{{trIndex}}" disabled>
				            		  	<option value="">select</option>
				            			</select> -->
									</div>
								</div>
								
								<div class="col-sm-2 padding-top-5" ng-if="row.isAgent">
									<label class="col-md-5 control-label bold"> Agent
										
									</label>
									<div class="col-md-7">
									 <label class="form-label-control" ng-bind="row.agentCode"></label>
										<!-- <input type="text" class="form-control input-sm" name="agentCode"  ng-model="row.agentCode" id="agentCode{{trIndex}}" required readonly/> -->
										<!-- <select  list ="agentList" ng-model="row.agentCode" ng-options="agent.agentCode as agent.agentCode for agent in agentList" id="agentCode{{trIndex}}" disabled>
				            		  	<option value="">select</option>
				            			</select> -->
				            		 </div>
								</div>
								
								<div class="col-sm-2 padding-top-5" ng-if="row.isLocation">
									<label class="col-md-5 control-label bold"> Location
										
									</label>
									<div class="col-md-7">
									 <label class="form-label-control" ng-bind="row.countryCode"></label>
												<!-- <input type="text" class="form-control input-sm" name="countryCode"  ng-model="row.countryCode" id="countryCode{{trIndex}}" required readonly/> -->
											<!-- <select  list ="countryList" ng-model="row.countryCode" ng-options="country.countryCode as country.countryCode for country in countryList" id="countryCode{{trIndex}}" disabled>
				            		  			<option value="">select</option>
				            				</select> -->
								           
								     </div>
								</div>
								<div class="col-sm-2 padding-top-5" ng-if="row.isCustomer">
									<label class="col-md-5 control-label bold"> Customer
										
									</label>
									<div class="col-md-7">
									 <label class="form-label-control" ng-bind="row.customerCode"></label>
										<!-- <input type="text" class="form-control input-sm" name="customerCode"  ng-model="row.customerCode" id="customerCode{{trIndex}}" required readonly/> -->
											<!-- <select  list ="customerList" ng-model="row.customerCode" ng-options="customer.customerCode as customer.customerCode for customer in customerList" id="customerCode{{trIndex}}" disabled>
				            		  			<option value="">select</option>
				            				</select> -->
								   </div>
								</div>
								<div class="col-sm-2 padding-top-5" ng-if="row.isSupplier">
									<label class="col-md-5 control-label bold"> Supplier
										
									</label>
									<div class="col-md-7">
									 <label class="form-label-control" ng-bind="row.supplierCode"></label>
										<!-- <input type="text" class="form-control input-sm" name="supplierCode"  ng-model="row.supplierCode" id="supplierCode{{trIndex}}" required readonly/> -->
										<!-- 	<select  list ="supplierList" ng-model="row.supplierCode" ng-options="supplier.supplierCode as supplier.supplierCode for supplier in supplierList" id="supplierCode{{trIndex}}" disabled>
				            		  			<option value="">select</option>
				            				</select> -->
								   	</div>
								</div>
								<div class="col-sm-2 padding-top-5" ng-if="row.isDesignation">
									<label class="col-md-5 control-label bold"> Designation
										
									</label>
									<div class="col-md-7">
									 <label class="form-label-control" ng-bind="row.designationCode"></label>
											<!-- <input type="text" class="form-control input-sm" name="designationCode"  ng-model="row.designationCode" id="designationCode{{trIndex}}" required readonly/> -->
											<!--  <select  list ="designationList" ng-model="row.designationCode" ng-options="designation.designationCode as designation.designationCode for designation in designationList" id="designationCode{{trIndex}}" disabled>
				            		  			<option value="">select</option>
				            				</select> -->
								  	</div>
								</div>
								<div class="col-sm-2 padding-top-5" ng-if="row.isCostCenter">
									<label class="col-md-5 control-label bold"> CostCtr
										
									</label>
									<div class="col-md-7">
									 <label class="form-label-control" ng-bind="row.costCenter"></label>
								             <!-- <input type="text" class="form-control input-sm"  id="CostCenter{{trIndex}}" ng-model="row.costCenter" name="CostCenter"/> -->
								     </div>
								</div>
								<div class="col-sm-2 padding-top-5" ng-if="row.isCompany">
									<label class="col-md-5 control-label bold"> Company
										
									</label>
									<div class="col-md-7">
									 <label class="form-label-control" ng-bind="row.companyCode"></label>
											<!-- <input type="text" class="form-control input-sm" name="companyCode"  ng-model="row.companyCode" id="companyCode{{trIndex}}" required readonly/> -->
											<!--  <select  list ="companyList" ng-model="row.companyCode" ng-options="company.companyCode as company.companyCode for company in companyList" id="companyCode{{trIndex}}" disabled>
				            		  			<option value="">select</option>
				            				</select> -->
								     </div>
								</div>
								<div class="col-sm-2 padding-top-5" ng-if="row.isQuantityGO">
									<label class="col-md-5 control-label bold">Qty(MT)GO</label>
									<div class="col-md-7">
									 <label class="form-label-control" ng-bind="row.quantityGO"></label>
								             <!-- <input type="text" class="form-control input-sm"  id="QuantityGO{{trIndex}}" ng-model="row.quantityGO" name="QuantityGO" readonly/> -->
								     </div>
								</div>
								<div class="col-sm-2 padding-top-5" ng-if="row.isQuantityFO">
									<label class="col-md-5 control-label bold">Qty(MT)FO</label>
									<div class="col-md-7">
									 <label class="form-label-control" ng-bind="row.quantityFO"></label>
								             <!-- <input type="text" class="form-control input-sm"  id="QuantityFO{{trIndex}}" ng-model="row.quantityFO" name="QuantityFO" readonly/> -->
								     </div>
								</div>
								</div>
						    </td> 		             	
				       </tr> 
			      	</tbody>
			      </table>
				</div>    <!-- /table-responsive -->
				<div class="row">
					<div class="col-sm-12">
						<div class="form-group pull-right">
					        <label class="col-md-3 control-label">Total Tc Amt ({{creditnoteAcctData.currencyCode}})</label>
					        <div class="col-md-3">
					         <label class="form-label-control" ng-bind="creditnoteAcctData.totalTCAmount"></label>
					         	<!-- <input type="text" class="form-control input-sm" name="totalTCAmount" data-ng-model="creditnoteAcctData.totalTCAmount"
				         	  			ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" disabled /> -->
					        </div>
					        <label class="col-md-3 control-label">Total Bc Amt ({{creditnoteAcctData.companyCurrency}})</label>
					        <div class="col-md-3">
					         <label class="form-label-control" ng-bind="creditnoteAcctData.totalBCAmount"></label>
					         	<!-- <input type="text" class="form-control input-sm" name="totalBCAmount" data-ng-model="creditnoteAcctData.totalBCAmount"
				         	  			ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" disabled /> -->
					        </div>
				       </div>
					</div>
				</div>
				
	
				<div class="row">
			     <div class="col-sm-12 col-md-12 col-lg-12">
			      <div class="content">
			      	<div class="form-actions">
			        <div class="row">
			         <div class="col-md-12">
			         <button class="btn btn-success" ng-click="pendingApprove(creditnoteAcctData.creditNoteCode)" type="button">
			        	  Approve
			          </button>
			     	<button class="btn btn-danger" ng-click="cancel()" type="button">
			       	 Cancel
			          </button>
			       	<!-- <button class="btn btn-success" ng-click="printDiv(creditnoteAcctData.creditNoteCode)"  type="button">
			        	  Print
			          </button> -->
			   		 </div>
			        </div>
			       </div>
			      </div>
			     </div>
	    		</div> <!-- /row -->
	   		</form>
	    </div> <!-- /panel-body -->
	</div> <!-- /panel-default-form -->
</div> <!-- /wrapper-md -->


<script type="text/ng-template" id="PurchaseCreditNoteapprovalNew">  
 
<div class="wrapper-md" style="height:168px;">
  <div class="panel-body padding-0">
    <div class="row">
	<legend>Invoice Date </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Date<span style="color:red;"> *</span></label>
		<div class="col-md-4">
			<ng-bs3-datepicker date-format="DD/MM/YYYY" ng-model="creditnoteAcctData.approveDate" 
		        			property="creditnoteAcctData.approveDate" id="approvedDate"  />
		</div>   
    </div>
   </div>
   <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">        
          <div class="form-actions m-b-none">          
            <button class="btn btn-info" type="button" id="approveBtn" ng-click="confirmDialog()">OK</button>
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
          </div>
        </div>
       </div>
  </div>
 </div>

</script>