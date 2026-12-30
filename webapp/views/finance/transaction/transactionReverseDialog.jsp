 <style>
 .ngdialog-overlay{
 
 }
.ngdialog.ngdialog-theme-plain .ngdialog-content {
	    max-width: 100%;
    width: 75%;
    position: absolute;
    top: 20%;
    left: 7%;
    margin: 0 auto;
}
.bootstrap-datetimepicker-widget{
	z-index:10000 !important;
}
</style>
<div class="wrapper-md">
	 <div class="panel-body float-left padding-0">
	 		<div class="row">
				<div class="col-sm-12 col-md-12 col-lg-12 ">
					<fieldset>
						<legend>Are you sure ? </legend>
						<div class="form-group" ng-if="screenNames=='payment' || screenNames=='RemittancePayment'">
		        			<label class="col-md-2 control-label line-height-30">Payment Date<span style="color:red;"> *</span></label>
		        			<div class="col-md-3">
		          				<div class="input-group input-append date">
			        			  	<input type="text" class="form-control input-sm" name="PaymentDate" id="txtcbPmtReverseDate"
			        			  	ng-model="cbReverseObj.cashbankPmtDate" placeholder='dd/mm/yyyy' />
			         				 <span class="input-group-addon add-on">
			         			  		<span class="glyphicon glyphicon-calendar"></span>
			         			 	</span>
			       				</div>
		        			</div>
		        			 <div class="form-group">
                           <label class="col-md-1 control-label line-height-30">Remarks<span style="color:red;">*</span></label>
<!-- 		             	<label for="inputPassword" class="control-label col-md-6 col-lg-6">Narration<span style="color: red;">*</span></label> -->
		       	         <div class="col-md-6">
			              <textarea id="txtNarration" ng-model="cbReverseObj.narration" name="Narration" friendly-name="Narration" validation="required" 
			        class="form-control input-sm journalVoucher-textBox" ></textarea>
		       	          </div>
	               	</div>
		        			
	     				</div>
	     				<div class="form-group" ng-if="screenNames=='receipt'">
		        			<label class="col-md-2 control-label line-height-30">Receipt Date<span style="color:red;"> *</span></label>
		        			<div class="col-md-3">
		          				<div class="input-group input-append date">
			        			  	<input type="text" class="form-control input-sm" name="Receipt Date" id="txtcbRcptReverseDate"
			        			  	ng-model="cbrcptReverseObj.cbReceiptDate" placeholder='dd/mm/yyyy' />
			         				 <span class="input-group-addon add-on">
			         			  		<span class="glyphicon glyphicon-calendar"></span>
			         			 	</span>
			       				</div>
		        			</div>
		        			  <div class="form-group">
                           <label class="col-md-1 control-label line-height-30">Remarks<span style="color:red;">*</span></label>
<!-- 		             	<label for="inputPassword" class="control-label col-md-6 col-lg-6">Narration<span style="color: red;">*</span></label> -->
		       	         <div class="col-md-6">
			              <textarea id="txtNarration" ng-model="cbrcptReverseObj.narration" name="Narration" friendly-name="Narration" validation="required" 
			        class="form-control input-sm journalVoucher-textBox" ></textarea>
		       	          </div>
	               	</div>
	               	
	               		<div class="form-group">
									<label class="col-md-1 control-label">File Upload</label>
									<div class="col-md-3"  >
										<div class="input-group">
											<input type="file" class="form-control input-sm" friendly-name="File Upload"
												name="excelfile" ng-model="excelfile" form-name="cashBankReceiptForm"
												onchange="angular.element(this).scope().uploadFile(this)" />

											<span class="input-group-btn ">
												<button class="btn btn-info input-sm" type="button"
													ng-disabled="cbrcptReverseObj.addblock" ng-click="adduploadfiles()" data-toggle="tooltip"
													title="Add File" form-name="cashBankReceiptForm">
													<i class="fa fa-plus"></i>
												</button>
											</span>
										</div>
									</div>
                                    </div>
                                    
                                    	<div class="col-sm-12 col-md-12 col-lg-12c">
									<div class=""
										ng-repeat="(tIndex, filelist) in cbrcptReverseObj.files">
										<a id="tbnewExport{{tIndex}}" style="display: none"
											href="quotationfilePath/{{cbrcptReverseObj.cbReceiptNo}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a> {{$index+1}} ) <a
											href="quotationfilePath/{{cbrcptReverseObj.cbReceiptNo}}/{{filelist.filename}}"
											download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>

										<div ng-if="filelist.invoiceno==''">
											<button class="btn btn-default input-sm" type="button"
												ng-click="deleteuploadfiles(filelist.filename)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash"></i>
											</button>
										</div>

									</div>
								</div>
		        			
	     				</div>
	     				<div class="form-group" ng-if="screenNames=='RemittanceReceipt'">
		        			<label class="col-md-2 control-label line-height-30">Receipt Date<span style="color:red;"> *</span></label>
		        			<div class="col-md-3">
		          				<div class="input-group input-append date">
			        			  	<input type="text" class="form-control input-sm" name="Receipt Date" id="txtcbRcptReverseDate"
			        			  	ng-model="cbrcptReverseObj.cbReceiptDate" placeholder='dd/mm/yyyy' />
			         				 <span class="input-group-addon add-on">
			         			  		<span class="glyphicon glyphicon-calendar"></span>
			         			 	</span>
			       				</div>
		        			</div>
	     				</div>
	     				
	     				<div class="form-group" ng-if="screenNames=='arreceipt'">
		        			<label class="col-md-2 control-label line-height-30">Receipt Date<span style="color:red;"> *</span></label>
		        			<div class="col-md-3">
		          			
			       				
			       				<ng-bs3-datepicker data-ng-model="cbrcptReverseObj.cbReceiptDatear" id="cbReceiptDate" name="cbReceiptDate" form-name="cashBankReceiptForm"
       data-ng-change="checkDatesCL(cbrcptReverseObj.cbReceiptDatear)" 
        friendly-name="CbReceipt Date" validation="required"/>
		        			</div>
		        			
		        			
	     				</div>
	     				<div class="form-group" ng-if="screenNames=='purchaseinvoice'">
		        			<label class="col-md-2 control-label line-height-30">Invoice Date<span style="color:red;"> *</span></label>
		        			<div class="col-md-3">
		          				<div class="input-group input-append date">
			        			  	<input type="text" class="form-control input-sm" name="Inovoice Date" id="txtPinReverseDate"
			        			  	ng-model="pinReverseObj.puchaseInvoiceDate" placeholder='dd/mm/yyyy' />
			         				 <span class="input-group-addon add-on">
			         			  		<span class="glyphicon glyphicon-calendar"></span>
			         			 	</span>
			       				</div>
		        			</div>
	     				</div>
	     				<div class="form-group" ng-if="screenNames=='journalvoucher'">
		        			<label class="col-md-1 control-label line-height-30">JV Date<span style="color:red;"> *</span></label>
		        			<div class="col-md-3">
		          				<div class="input-group input-append date">
		          					<input type="text" class="form-control input-sm" name="JV Date" id="txtJvReverseDate"
			        			  	ng-model="jvReverseObj.dataOfIssue" placeholder='dd/mm/yyyy' />
			        			  	
			        			  	<!-- <input type="text" class="form-control input-sm" name="JV Date" id="txtJvReverseDate"
			        			  	ng-model="jvReverseObj.dataOfIssue" placeholder='dd/mm/yyyy' /> -->
			         				 <span class="input-group-addon add-on">
			         			  		<span class="glyphicon glyphicon-calendar"></span>
			         			 	</span>
			       				</div>
                            </div>
                           <div class="form-group">
                           <label class="col-md-1 control-label line-height-30">Remarks<span style="color:red;">*</span></label>
<!-- 		             	<label for="inputPassword" class="control-label col-md-6 col-lg-6">Narration<span style="color: red;">*</span></label> -->
		       	         <div class="col-md-6">
			              <textarea id="txtNarration" ng-model="jvReverseObj.narration" name="Narration" friendly-name="Narration" validation="required" 
			        class="form-control input-sm journalVoucher-textBox" rows="1.5"></textarea>
		       	          </div>
	               	</div>
	     				</div>
	     				<div class="form-group" ng-if="screenNames=='approvalDialog'">
		        			<label class="col-md-2 control-label line-height-30">Approval Date<span style="color:red;"> *</span></label>
		        			<div class="col-md-3">
		          				<div class="input-group input-append date" id="approval_Date">
			        			  	<input type="text" class="form-control input-sm" name="Approval Date" id="approvalDate"
			        			  	ng-model="prepaidExp.approvalDate" placeholder='dd/mm/yyyy' />
			         				 <span class="input-group-addon add-on">
			         			  		<span class="glyphicon glyphicon-calendar"></span>
			         			 	</span>
			       				</div>
		        			</div>
	     				</div>
	     				<div class="form-group" ng-if="screenNames=='lpo'">
		        			<label class="col-md-2 control-label line-height-30">LPO Date<span style="color:red;"> *</span></label>
		        			<div class="col-md-3">
		          				<div class="input-group input-append date">
		          					<input type="text" class="form-control input-sm" name="LPO Date" id="txtLpoReverseDate"
			        			  	ng-model="lpoData.lpoDate" placeholder='dd/mm/yyyy' />

			         				 <span class="input-group-addon add-on">
			         			  		<span class="glyphicon glyphicon-calendar"></span>
			         			 	</span>
			       				</div>
		        			</div>
	     				</div>
	     				<div class="form-group" ng-if="screenNames=='pcn'">
		        			<label class="col-md-2 control-label line-height-30">PCN Date<span style="color:red;"> *</span></label>
		        			<div class="col-md-3">
		          				<div class="input-group input-append date">
		          					<input type="text" class="form-control input-sm" name="PCN Date" id="txtpcnDate"
			        			  	ng-model="pcnData.pcnDate" placeholder='dd/mm/yyyy' />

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
			     <div class="col-sm-12 col-md-12 col-lg-12">			     
			      	<div class="form-actions m-b-none">	
			      	<button class="btn btn-info" type="button" ng-click="viewreversejv()" ng-if="screenNames=='journalvoucher'">View</button>		       
			       		<button class="btn btn-info" type="button" ng-click="reverseConfirm()">Reverse</button>
						<button class="btn btn-danger" ng-click="closeLPOReverseDialog()">Cancel</button>			        
			       </div>
			     </div>
			    </div>
	 </div>
 </div>