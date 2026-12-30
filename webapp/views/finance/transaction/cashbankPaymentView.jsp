<style>
 table.dataTable thead .sorting:after { 
   content: ""; 
 } 
 select{ 
 -webkit-appearance: none; 
   padding: 0; 
  text-indent: 8px; 
   padding : 0 !important; 
 } 
 .input-group-addon{ 
 display:none !important; 
 }
 .form-control[disabled], .form-control[readonly], fieldset[disabled] .form-control 


 { 
  background-color:white !important; 
  border:0px !important; 
 } 
 .b-grey{ 
 border:0px !important;
}


.small-table th, .small-table td {
    padding: 4px 6px !important;
    font-size: 12px;             
}

.small-table {
    width: 80% !important;     
    margin: auto;              
}



</style>

<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
      <a>Finance</a>
    </li>
    <li>
      <a x-ui-sref="app.finance.transaction.creditnotehdr.list">Transactions</a>
    </li>
    <li>
     <a x-ui-sref="app.finance.transaction.creditnotehdr.list">{{cbpModuleTitle || 'Cash Bank Payment'}}</a>
    </li>
    <li>
     <a x-ui-sref="#">View</a>
    </li>
   </ol>
  </div>
  <div class="panel-body">
   <form name="cashbankpaymentForm" class="form-horizontal" novalidate>
    <div class="row book-widget-row">
     <div class="col-sm-12">
     <fieldset ng-disabled="viewDisable">
	     <div class="col-sm-4">
	     <!-- cashbankpaymentModelData.cbVoucherNo -->
	     	<div class="form-group" data-ng-if="isView">
		        <label class="col-md-5 control-label">Voucher No </label>
		        <div class="col-md-7">		          	
			          <input type="text" class="form-control input-sm" name="Voucher No" id="txtVoucherNo"
			          ng-model="cashbankpaymentModelData.cbVoucherNo"  />			          
			        
		        </div>
	     	</div>
	     	<div class="form-group">
		        <label class="col-md-5 control-label">Payment Date </label>
		        <div class="col-md-7">
		          	<div class="input-group input-append date" id="cashbankPmt_Date">
			          <input type="text" class="form-control input-sm" name="PaymentDate" id="txtCashbankPmtDate"
			          ng-model="cashbankpaymentModelData.cashbankPmtDate"  />
			          <span class="input-group-addon add-on">
			           <span class="glyphicon glyphicon-calendar"></span>
			          </span>
			        </div>
		        </div>
	     	</div>
	     	<div class="form-group ">
		        <label class="col-md-5 control-label">Company </label>
		        <div class="col-md-7">
		            <input type="text" class="form-control input-sm" name="cmbCompanyName" id="cmbCompanyName"
			          ng-model="cashbankpaymentModelData.companyName"  />
		        </div>
	       	</div>
	      	<div class="form-group">
		        <label class="col-md-5 control-label">Payment Type </label>
		        <div class="col-md-7 ">
			        <input type="text" class="form-control input-sm" ng-model="cashbankpaymentModelData.pmtType"
			         id="pmtType" >
		        </div>
	       	</div>
	        	<div class="form-group" id="bankaccountgroup" ng-if="cashbankpaymentModelData.pmtType=='bank'"> 
		        <label class="col-md-5 control-label">Bank Acct </label>
		        <div class="col-md-7">
			        <input class="form-control input-sm" ng-model="cashbankpaymentModelData.accountName"
			         id="accountbankName" ng-options="bankAcc.id as bankAcc.text for bankAcc in bankAccountList"></input>
		        </div>
	     	</div> 
	     	 <div class="form-group" id="cashaccountgroup" ng-if="cashbankpaymentModelData.pmtType=='cash'"> 
		        <label class="col-md-5 control-label">Cash Acct </label>
		        <div class="col-md-7">
			        <input class="form-control input-sm" ng-model="cashbankpaymentModelData.accountName"
			         id="account Name" ng-options="cashAcc.id as cashAcc.text for cashAcc in cashAccountList"></input>
		        </div>
	     </div>
	     
	     
	    </div>
	    <div class="col-sm-4">

	     	<div class="form-group">
		        <label class="col-md-5 control-label">Currency </label>
		        <div class="col-md-7">
		        	<input type="text" class="form-control input-sm" id="currencyCode" name="currencyCode"
		        	ng-model="cashbankpaymentModelData.acctCurrency"   />
		        </div>
	       	</div>
	       	<div class="form-group">
		        <label class="col-md-5 control-label">Exchange Rate </label>
		        <div class="col-md-7">
		         	<input type="text" class="form-control input-sm" id="exgRate" name="exgRate"
		         	ng-model="cashbankpaymentModelData.exchangerate"  />
		        </div>
	       	</div>
	     	<div class="form-group" >
		        <label class="col-md-5 control-label">Paid To</label>
		        <div class="col-md-7">
		        	<input type="text" class="form-control input-sm" id="paidTo" name="paidTo"
		        	ng-model="cashbankpaymentModelData.paidTo"   />
		        </div>
	       	</div>

			 <div class="form-group">
		        <label class="col-md-5 control-label">TC Amount </label>
		        <div class="col-md-7">
		         	<input type="text" class="form-control input-sm" id="tcAmount" name="tcAmount" data-ng-model="cashbankpaymentModelData.tcAmountHdr | number:2" 
		         	  />
		        </div>
		    </div>
		     <div class="form-group">
		        <label class="col-md-5 control-label">Local Amount(AED)</label>
		        <div class="col-md-7">
		         	<input type="text" class="form-control input-sm" id="localAmount" name="localAmount" data-ng-model="cashbankpaymentModelData.localAmount | number:2" 
		         	  />
		        </div>
		    </div>
		    <div class="form-group">
										<label class="col-md-5 control-label ">Attached
											Files</label>
										<div class=""
											ng-repeat="(tIndex, filelist) in cashbankpaymentModelData.files">
											<a id="tbnewExport{{tIndex}}" style="display: none"
												href="quotationfilePath/{{filelist.invoiceno}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a href="quotationfilePath/{{filelist.invoiceno}}/{{filelist.filename}}"
													download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a> <a cbp-preview="quotationfilePath/{{filelist.invoiceno}}/{{filelist.filename}}"></a>
												
												
												
												
												
											<br>
											

										</div>
									</div>
		    
		    
		    
		    
<!-- 		     <div class="form-group" id="bankaccountgroup" ng-if="cashbankpaymentModelData.payOrderNo!=''">  -->
<!-- 		        <label class="col-md-5 control-label">Allocated To </label> -->
<!-- 		        <div class="col-md-7"> -->
<!-- 			        <input class="form-control input-sm" ng-model="cashbankpaymentModelData.payOrderNo" -->
<!-- 			        ></input> -->
<!-- 		        </div> -->
<!-- 	     	</div> -->
		    
	    </div>
	    <div class="col-sm-4" >
	    	<div class="form-group"  >
		        <label ng-if="cashbankpaymentModelData.bankMode === 'CHEQUE'" class="col-md-5 control-label">Cheque No</label>
		       <label ng-if="cashbankpaymentModelData.bankMode === 'TT'" class="col-md-5 control-label">TT No</label>
		       <label ng-if="cashbankpaymentModelData.bankMode === 'CD'" class="col-md-5 control-label">Card No</label>

		        <div class="col-md-7">
		        	<input type="text" class="form-control input-sm" id="chequeNo" name="chequeNo"
		        	ng-model="cashbankpaymentModelData.chequeNo" />
		        </div>
	       	</div>
	       	<div class="form-group" ng-if="cashbankpaymentModelData.bankMode !== 'CD'">
		           <label ng-if="cashbankpaymentModelData.bankMode === 'CHEQUE'" class="col-md-5 control-label">Cheque Date</label>
		       <label ng-if="cashbankpaymentModelData.bankMode === 'TT'" class="col-md-5 control-label">TT Date</label>
		        <div class="col-md-7">
		       		 <div class="input-group input-append date" id="cheque_Date">
			          <input type="text" class="form-control input-sm" name="ReceiptDate" id="txtChequeDate"
			          ng-model="cashbankpaymentModelData.chequeDate" placeholder='dd/mm/yyyy' />
<!-- 			          <span class="input-group-addon add-on"> -->
<!-- 			           <span class="glyphicon glyphicon-calendar"></span> -->
<!-- 			          </span> -->
			        </div>
		        </div>
	     	</div>
	     	
	     	<div class="form-group" >
		        <label class="col-md-5 control-label">Narration </label>
		        <div class="col-md-7">
		        	<input type="text" cols="5" rows="2" class="form-control input-sm" id="narration" name="narration"
		        	ng-model="cashbankpaymentModelData.narration"  ></input>
		        </div>
	       	</div>
		       	<div class="form-group" ng-if="cashbankpaymentModelData.level1ApprovedBy">
			        <label class="col-md-5 control-label">Remarks &ndash; First Level Approver</label>
			        <div class="col-md-7">
			        	<textarea class="form-control input-sm" rows="2" readonly
			        	ng-model="cashbankpaymentModelData.level1Remarks"></textarea>
			        </div>
		       	</div>
		       	<div class="form-group" ng-if="cashbankpaymentModelData.level1ApprovedBy">
			        <label class="col-md-5 control-label">Remarks &ndash; Final Level Approver</label>
			        <div class="col-md-7">
			        	<textarea class="form-control input-sm" rows="2" readonly
			        	ng-model="cashbankpaymentModelData.level2Remarks"></textarea>
			        </div>
		       	</div>
	       	
		   <div class="form-group">
		        <label class="col-md-5 control-label">BC Amount({{companyCurrency}}) </label>
		        <div class="col-md-7">
		        	<input type="text" class="form-control input-sm" id="bcAmount" name="bcAmount"
		        	data-ng-model="cashbankpaymentModelData.bcAmountHdr | number:2" />
		        </div>
	       	</div>
	       	
	       	<!-- Is Trade Transaction
	       	<div class="form-group">
										<label class="control-label col-md-5 ">Is Trade Transaction</label>
										<div class="col-md-7">
											<input type="checkbox" class="checkbox style-0"
												checked="checked" name="ttl" ng-model="cashbankpaymentModelData.tradeflag">
											<i></i>
										</div>
									</div>
	       	-->
									
									<div class="form-group">
		        <label class="col-md-5 control-label">InterCompany JV</label>
		        <div class="col-md-7">
		       <!--  	<input type="text" class="form-control input-sm" id="refNo" name="refNo"
		        	data-ng-model="cashbankpaymentModelData.refNo" /> -->
		        	
		        	<a style="color: blue;"
								href="#/transaction/journalvoucher/view/{{cashbankpaymentModelData.intercompanyJv}}"
								target="_blank" class="tool-tip-span font-blue ng-scope ng-binding" ng-bind="cashbankpaymentModelData.intercompanyJv"> </a>
		        </div>
	       	</div>
	       	
	       	  	<div class="form-group" >
		        <label class="col-md-5 control-label">Created Date </label>
		        <div class="col-md-7">
		        	<input type="text" cols="5" rows="2" class="form-control input-sm" id="date" name="date"
		        	ng-model="cashbankpaymentModelData.createddate"  ></input>
		        </div>
	       	</div>
	       	
	       	  	<div class="form-group" >
		        <label class="col-md-5 control-label">Approved Date </label>
		        <div class="col-md-7">
		        	<input type="text" cols="5" rows="2" class="form-control input-sm" id=""date"" name="date"
		        	ng-model="cashbankpaymentModelData.approveddate"  ></input>
		        </div>
	       	</div>
		    
	    </div>
	    </fieldset>

						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="control-label col-md-5 bold">File Upload</label>
								<div class="col-md-7">

									<div class="input-group">
										<input type="file" class="form-control input-sm"
											name="excelfile"
											onchange="angular.element(this).scope().uploadFile(this)" />

										<span class="input-group-btn">
											<button class="btn btn-info input-sm" type="button"
												ng-disabled="cashbankpaymentModelDataTemp.addblock"
												ng-click="adduploadfiles()" data-toggle="tooltip"
												title="Add File">
												<i class="fa fa-plus"></i>
											</button>
										</span>
									</div>

									<button class="btn btn-success" type="button"
										style="margin-top: 6px;"
										ng-click="upload(cashbankpaymentModelData.cbVoucherNo)">
										<i class="fa fa-save"></i> Upload
									</button>

									<div ng-show="files.length > 0" style="margin-top: 6px;">
										<strong>Files</strong>
										<div ng-repeat="(tIndex, f) in files">

											{{$index+1}} ) {{f.filename}}
											<button class="btn btn-default input-sm" type="button"
												ng-click="deleteuploadfiles(f.filename)"
												data-toggle="tooltip" title="Delete temp file">
												<i class="fa fa-trash" style="font-size: 18px; color: red"></i>
											</button>
										</div>
									</div>

								</div>
							</div>
						</div>


					</div>
   </div>
    <div class="table-responsive clear">
      <table class="table table-striped b-t b-light">
        <thead>
          <tr>
            <!-- <th colspan=1 class="width_10 text-center">Sub Group</th> -->
             <!-- <th colspan=1 class="width_13 text-center">Company</th> -->
            <th colspan=1 class="width_13 text-center">Account Name</th>
            <th colspan=1 class="width_10 text-center">Sub Account Code</th>
            <th colspan=1 class="width_10 text-center">Short Detail</th>
            <th colspan=1 class="width_8 text-center">Currency</th>
            <th colspan=1 class="width_13 text-center">Exchange Rate</th>
            <th colspan=1 class="width_8 text-center">Local Amt(AED)</th>
            <th colspan=1 class="width_8 text-center">TC Amt</th>
            <th colspan=1 class=" width_8 text-center">BC Amt({{companyCurrency}})</th>
            <th colspan=1 class="width_1"></th>
          </tr>
        </thead>
        <!-- <tbody ng-repeat="(trIndex, row) in cbptable.cbpTblRow"> -->
        <tbody ng-repeat="(trIndex, row) in cashbankpaymentModelData.cbptables">
        
        	<tr>
	            <td class="padding-both-side-2">
	            	<div class="row">
	            		<div class="col-xs-12">
							<input type="text" class="form-control input-sm" ng-model="row.accountHeadName" id="account{{trIndex}}" ng-disabled="viewDisable"
							name="AccountName{{trIndex}}" 
							>
							<!-- <input type="text" class="form-control input-sm" data-ng-model="row.accountHeadName" ng-disabled="true" /> -->
	        			</div>
	        		</div>
	        	</td>
	        	<!-- Sub Account Code -->
	        	<td class="padding-both-side-2">
	            	<div class="row">
	            		<div class="col-xs-12">
		              		<input type="text" class="form-control input-sm" ng-model="row.subAccountName" id="subAccount{{trIndex}}"
							ng-disabled="viewDisable">
							<!-- <input type="text" class="form-control input-sm" data-ng-model="row.subAccountName" ng-disabled="true" /> -->
	        			</div>
	        		</div>
	        	</td>
	        	<!-- code changed for Auto suggestion text box -->
		        <td class="padding-both-side-2">
		        	<div class="row">
	            		<div class="col-xs-12">
		              		 <input type="text" class="form-control input-sm" 
 								name="pmtOrderNo" ng-model="row.cbpdtlPmtOrderNo"
 								 name="shortDetail{{trIndex}}"
								 ng-disabled="viewDisable"/>
	        			</div>
	        		</div>
	        	</td>
	          	<td class="width_10">
	          		<div class="row" >
	            		<div class="col-xs-12">
	            			<input type="text" class="form-control input-sm" id="cbpdtlCurrencyCode{{trIndex}}"
	            			ng-model="row.cbpdtlCurrencyCode"   name="currency{{trIndex}}"
							 ng-disabled="viewDisable"></selectivity>
	              		</div>
	              	</div>
	            </td>
	            <td>
	            	<div class="row" >
	            		<div class="col-xs-12">
	         	  			<input type="text" class="form-control input-sm" id="cbpdtlExgRate{{trIndex}}" 
	         	  			data-ng-model="row.cbpdtlExgRate" name="cbpdtlExgRate{{trIndex}}"
							 ng-disabled="viewDisable"/>
	              		</div>
	              	</div>
	            </td>
	            
	            <td>
		           	<div class="row">
		           		<div class="col-xs-12">
		        	  		<input type="text" class="form-control input-sm" name="localAmount" data-ng-model="row.localAmount | number:2"
							  name="localAmount{{trIndex}}"
							ng-disabled="viewDisable"/>
		             	</div>
		            </div>
	            </td>
	            
	             <td>
		           	<div class="row">
		           		<div class="col-xs-12">
		        	  		<input type="text" class="form-control input-sm" name="cbpDtlTcAmount" data-ng-model="row.cbpDtlTcAmount | number:2"
		        	  		
							  name="cbpDtlTcAmount{{trIndex}}"
							ng-disabled="viewDisable"/>
		             	</div>
		            </div>
	            </td>
	            
	            <td>
		           	<div class="row">
		           		<div class="col-xs-12">
		        	  		<input type="text" class="form-control input-sm" name="cbpDtlBcAmount" data-ng-model="row.cbpDtlBcAmount | number:2"
		        	  		 
							 name="cbpDtlBcAmount{{trIndex}}"
							 ng-disabled="viewDisable"/>
		             	</div>
		            </div>
	            </td>
	           
	           </tr>
	           <tr>
		        	<td colspan="12">
			        	<div class="col-sm-12">
			        	<fieldset ng-disabled="viewDisable">
			        	<!-- Attributes list -->
			        	<!-- <div class="col-sm-3" >
			        	<label class="col-md-5 control-label"> Attriutes </label>
			        	</div> -->
			        	<div class="col-sm-2 padding-top-5" ng-if="row.isVoyage">
							<label class="col-md-5 control-label"> Voyage
								
							</label>
							<div class="col-md-7">
						              <select class="form-control input-sm" id="voyageCode{{trIndex}}" ng-model="row.voyageCode" ng-options="voy.id as voy.text for voy in voyageList">
								 		</select>
						     </div>
						</div>
			        	<div class="col-sm-2 padding-top-5" ng-if="row.isVessel">
							<label class="col-md-5 control-label"> Vessel
								
							</label>
							<div class="col-md-7">
						           <select class="form-control input-sm" id="vesselCode{{trIndex}}" ng-model="row.vesselCode" ng-options="ves.id as ves.text for ves in vesselList">
								   </select>
						     </div>
						</div>
						<div class="col-sm-2 padding-top-5" ng-if="row.isService">
							<label class="col-md-5 control-label"> Service
								
							</label>
							<div class="col-md-7">
						             <select class="form-control input-sm" id="sectorCode{{trIndex}}" ng-model="row.sectorCode" ng-options="sec.id as sec.text for sec in sectorList">
								 	 </select>
						     </div>
						</div>
						<div class="col-sm-2 padding-top-5" ng-if="row.isEmployee">
							<label class="col-md-5 control-label"> Employee
								
							</label>
							<div class="col-md-7">
						           <select class="form-control input-sm" id="employeeCode{{trIndex}}" ng-model="row.employeeCode" ng-options="emp.id as emp.text for emp in employeeList">
								   </select>
						     </div>
						</div>
						<div class="col-sm-2 padding-top-5" ng-if="row.isPort">
							<label class="col-md-5 control-label"> Port
								
							</label>
							<div class="col-md-7">
						           <select class="form-control input-sm" id="portCode{{trIndex}}" ng-model="row.portCode" ng-options="port.id as port.text for port in portList">
								   </select>
						     </div>
						</div>
						
						<div class="col-sm-2 padding-top-5" ng-if="row.isPortSequence">
							<label class="col-md-5 control-label"> Port.Seq
								
							</label>
							<div class="col-md-7">
						          <input type="text" class="form-control input-sm"  id="PortSequence{{trIndex}}" ng-model="row.portSequence" name="PortSequence"/>
						     </div>
						</div>
						
						<div class="col-sm-2 padding-top-5" ng-if="row.isDepartment">
							<label class="col-md-5 control-label"> Department
								
							</label>
							<div class="col-md-7">
						           <select class="form-control input-sm" id="departmentCode{{trIndex}}" ng-model="row.departmentCode" ng-options="dep.id as dep.text for dep in departmentList">
								   </select>
						     </div>
						</div>
						
						<div class="col-sm-2 padding-top-5" ng-if="row.isAgent">
							<label class="col-md-5 control-label"> Agent
								
							</label>
							<div class="col-md-7">
						           <select class="form-control input-sm" id="agentCode{{trIndex}}" ng-model="row.agentCode" ng-options="agent.id as agent.text for agent in agentList">
								   </select>
						     </div>
						</div>
						
						<div class="col-sm-2 padding-top-5" ng-if="row.isLocation">
							<label class="col-md-5 control-label"> Location
								
							</label>
							<div class="col-md-7">
						             <select class="form-control input-sm" id="countryCode{{trIndex}}" ng-model="row.countryCode" ng-options="country.id as country.text for country in countryList">
								 	 </select>
						     </div>
						</div>
						<div class="col-sm-2 padding-top-5" ng-if="row.isCustomer">
							<label class="col-md-5 control-label"> Customer
								
							</label>
							<div class="col-md-7">
						             <select class="form-control input-sm" id="customerCode{{trIndex}}" ng-model="row.customerCode" ng-options="cus.id as cus.text for cus in customerList">
								 	 </select>
						     </div>
						</div>
						<div class="col-sm-2 padding-top-5" ng-if="row.isSupplier">
							<label class="col-md-5 control-label"> Supplier
								
							</label>
							<div class="col-md-7">
						             <select class="form-control input-sm" id="supplierCode{{trIndex}}" ng-model="row.supplierCode" ng-options="sup.id as sup.text for sup in supplierList">
								 	 </select>
						     </div>
						</div>
						<div class="col-sm-2 padding-top-5" ng-if="row.isDesignation">
							<label class="col-md-5 control-label"> Designation
								
							</label>
							<div class="col-md-7">
						             <select class="form-control input-sm" id="designationCode{{trIndex}}" ng-model="row.designationCode" ng-options="desig.id as desig.text for desig in designationList">
								 	 </select>
						     </div>
						</div>
						<div class="col-sm-2 padding-top-5" ng-if="row.isCostCenter">
							<label class="col-md-5 control-label"> CostCtr
								
							</label>
							<div class="col-md-7">
						             <input type="text" class="form-control input-sm"  id="CostCenter{{trIndex}}" ng-model="row.costCenter" name="CostCenter"/>
						     </div>
						</div>
						<div class="col-sm-2 padding-top-5" ng-if="row.isCompany">
							<label class="col-md-5 control-label"> Company
								
							</label>
							<div class="col-md-7">
						             <select class="form-control input-sm" id="companyCode{{trIndex}}" ng-model="row.companyCode" ng-options="company.id as company.text for company in companyList">
								 	 </select>
						     </div>
						</div>
						<div class="col-sm-2 padding-top-5" ng-if="row.isQuantityGO">
							<label class="col-md-5 control-label">Qty(MT)GO</label>
							<div class="col-md-7">
						             <input type="text" class="form-control input-sm"  id="QuantityGO{{trIndex}}" ng-model="row.quantityGO" name="QuantityGO"/>
						     </div>
						</div>
						<div class="col-sm-2 padding-top-5" ng-if="row.isQuantityFO">
							<label class="col-md-5 control-label">Qty(MT)FO</label>
							<div class="col-md-7">
						             <input type="text" class="form-control input-sm"  id="QuantityFO{{trIndex}}" ng-model="row.quantityFO" name="QuantityFO"/>
						     </div>
						</div>
						</fieldset>
						</div>
				    </td> 		             	
		       </tr>
      	</tbody>
      </table>
      <div class="row">
		<div class="col-sm-12">
		<fieldset ng-disabled="viewDisable">
			<div class="form-group pull-right">
		       
		       	<label class="col-md-2 control-label">Total Local Amt(AED)</label>
		        <div class="col-md-2">
		         	<input type="text" class="form-control input-sm" name="totalTCAmount" data-ng-model="cashbankpaymentModelData.localAmountDtl | number:2"
	         	  			 step="0.01" disabled />
		        </div>
		        
		        <label class="col-md-2 control-label">Total TC Amt</label>
		        <div class="col-md-2">
		         	<input type="text" class="form-control input-sm" name="totalTCAmount" data-ng-model="cashbankpaymentModelData.tcAmountDtl | number:2"
	         	  			 step="0.01" disabled />
		        </div>
		        
		         <label class="col-md-2 control-label">Total BC Amt</label>
		        <div class="col-md-2">
		         	<input type="text" class="form-control input-sm" name="totalBCAmount" data-ng-model="cashbankpaymentModelData.bcAmountDtl | number:2"
	         	  			 step="0.01" disabled />
		        </div>
	       </div>
	       </fieldset>
		</div>
	</div>
	<br>
		<br>
		
		<button class="btn btn-primary"  ng-if="cashbankpaymentModelData.cbpInvoiceDtl && cashbankpaymentModelData.cbpInvoiceDtl.length > 0"
        ng-click="toggleInvoiceDetails()">
    {{ showInvoiceDetails ? 'Hide Invoice Details' : 'Show Invoice Details' }}
</button>
		

<table  ng-show="showInvoiceDetails" class="table table-striped b-t b-light dotted-border small-table" 
       border="1" cellspacing="0" cellpadding="2">												<thead>					
													<tr>
														<th class="width_15 dotted-border" align="center"><span class="bold">Invoice No</span></th>
														<th class="width_15 dotted-border" align="center"><span class="bold">Party Invoice No</span></th>
														<th class="width_9 text-center v-middle">Invoice Posted Date</th>
											            <th class="width_7 text-center v-middle">Currency</th>
											             <th class="width_7 text-center v-middle">Ex-Rate</th>
														<th class="width_10 dotted-border" align="center"><span class="bold">Received TC Amount</span></th>
														<th class="width_10 dotted-border" align="center"><span class="bold">Received BC Amount</span></th>
														 <th class="width_15 text-center v-middle">Files</th>
													</tr>
												</thead>
												<tbody>
												<tr ng-repeat="objDet in cashbankpaymentModelData.cbpInvoiceDtl">
												    <td align="text-center">{{objDet.invoiceNo}}</td>
												    <td align="text-center">{{objDet.partyInvoiceNo}}</td>
												    <td class="text-center">{{objDet.invoicedate}}</td>
													<td class="text-center">{{objDet.currency}}</td>
													<td class="text-center">{{objDet.exchangerate}}</td>
												    <td align="text-center">{{objDet.receivedAmount | number:2}}</td>
												    <td align="text-center">{{objDet.receivedAmountUSD | number:2}}</td>
												 	<td>

													    
													    <span ng-if="!objDet.invoiceFilesList || objDet.invoiceFilesList.length === 0">
													        No files
													    </span>										
													    <a id="RPTExport" style="display: none" ng-href="{{fileName1}}" download="{{fileName}}"></a> 
														<span
																	ng-if="objDet.invoiceFilesList && objDet.invoiceFilesList.length > 0"
																	class="glyphicon glyphicon-download-alt"
																	style="cursor: pointer; color: orange; font-size: 18px;"
																	title="Download All Files"
																	ng-click="downloadZip(objDet.invoiceNo)"> 
													  </span><div ng-repeat="invFile in objDet.invoiceFilesList" style="text-align:left;white-space:nowrap;">{{invFile.filename}} <a cbp-preview="quotationfilePath/{{invFile.invoiceno}}/{{invFile.filename}}"></a></div> </td>
													  </tr>
												
												</tbody>
											</table><br>
	
	 <div class="row">
	     <div class="col-sm-12 col-md-12 col-lg-12">
	      <div class="content">
	      	<div class="form-actions">
	        <div class="row">
	         <div class="col-md-12">
	          <button class="btn btn-danger" ng-if="paymentTable==false" ng-click="cancel()" type="button">
	           <i class="fa fa-close"></i>
	           Cancel
	          </button>
	           <button class="btn btn-success" ng-if="paymentTable==false" ng-click="printPaymentVoucherDiv(cashbankpaymentModelData.cbVoucherNo)"  type="button">
	        	  Print
	          </button>
	          <button class="btn btn-danger" ng-if="paymentTable==true" ng-click="cancel1()" type="button">
	           <i class="fa fa-close"></i>
	           Cancel
	          </button>
	         </div>
	        </div>
	       </div>
	      </div>
	     </div>
	    </div>
      
	</div>    <!-- /table-responsive -->
	 
   </form>
  </div>
 </div>
</div>