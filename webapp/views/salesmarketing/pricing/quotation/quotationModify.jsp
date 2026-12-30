<style>
.multiselect {
width:179px
}

</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">
									<selectivity list="mloMasterList"
										property="quotation.mloshtname" id="mloshortnamemode_id"
										ng-model="quotation.mloshtname"></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">SERVICE</label>
								<div class="col-md-7">
									<selectivity list="sectorList" property="quotation.sector"
										id="service_id" ng-model="quotation.sector"></selectivity>
								</div>
							</div>
							
								<div class="form-group ">
								<label for="inputPassword" class="col-md-5 control-label">Service Hub
									 </label>

								<div class="col-md-7">

									<selectivity list="companyList"
										property="quotation.sectorcompany" id="sectorcompany_id"
										name="sectorcompany_id" ng-model="quotation.sectorcompany"></selectivity>

								</div>



							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-7">
								 	
										 <select ng-model="pol" multiple="multiple"
              id="pol"  name="pol" ng-options="option for option in portList">
         </select>
         
								</div>
							</div>
							
									<div class="form-group">
								<label class="col-md-5 control-label">POL ISO CODE</label>
								<div class="col-md-7">
								 	
										 <select ng-model="poliso" multiple="multiple"
              id="poliso"  name="poliso" ng-options="option.id as option.text for option in portiso">
         </select>
         
								</div>
							</div>
							
							
								<div class="form-group ">
								<label for="inputPassword" class="col-md-5 control-label"> Quotation Type
									 </label>

								<div class="col-md-7">
									
									<selectivity list="quotationTypeList"
									property="quotation.quotationType" id="quotationType_id"
									name="quotationType_id" ng-model="quotation.quotationType" 
									object="quotationType" friendly-name="Quotation Type"
									></selectivity>
									
									

								</div>



							</div>
							
						</fieldset>
					</div>
					
					
				
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-7">
									 	
											
										 <select ng-model="pod" multiple="multiple"
              id="pod"  name="pod" ng-options="option for option in portList">
         </select>
								</div>
							</div>
							
								<div class="form-group">
								<label class="col-md-5 control-label" style="
    padding-right: initial">POD ISO CODE</label>
								<div class="col-md-7">
								 	
										 <select ng-model="podiso" multiple="multiple"
              id="podiso"  name="podiso" ng-options="option.id as option.text for option in portiso">
         </select>
         
								</div>
							</div>
						
						</fieldset>
					</div>
						<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
						<div class="form-group">
								<label class="col-md-5 control-label">PAYER</label>
								<div class="col-md-6">
									<selectivity list="payerList" property="quotation.payerCode"
										id="payer_id" ng-model="quotation.payerCode"></selectivity>
								</div>
							</div>
								<div class="form-group">
								<label class="col-md-5 control-label">Valid To </label>
								<div class="col-md-6 inputGroupContainer">
									<div class="input-group input-append date" id="validToDate">
										<input type="text" class="form-control input-sm"
											name="validTo" id="validTo" ng-model="quotation.validTo"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
						</div>
				</div>
				<div class="pull-right">
					<div class="row">
						<div class="col-md-12 ">

 <button class="btn btn-danger" ng-click="cancel()"
           type="button">
           <i class="fa fa-close"></i> Cancel
          </button>
							<button class="btn btn-success" type="button"
								tooltip="CREATE NEW QUOTE" ng-click="createnewQuote('createnewQuote')">
								CREATE NEW QUOTE</button>



					 	<button class="btn btn-success" type="button"
								tooltip="EXTEND A QUOTE" ng-click="createnewQuote('extendquote')">
								EXTEND A QUOTE</button> 



						<!-- 	<button class="btn btn-success" type="button"
								tooltip="UPDATE A PAYER" ng-click="createnewQuote('updateQuote')">
								UPDATE A PAYER</button>  -->



						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form"
		>
		<div class="panel-heading panel-heading-form font-bold" ng-if="type=='createnewQuote'">
			<ol class="breadcrumb padding-left-0">
				<li><a>CREATE NEW QUOTE</a></li>
			</ol>
		</div>

	<div class="panel-heading panel-heading-form font-bold" ng-if="type=='extendquote'">
			<ol class="breadcrumb padding-left-0">
				<li><a>EXTEND A QUOTE</a></li>
			</ol>
		</div>
		
		<div class="panel-heading panel-heading-form font-bold" ng-if="type=='updateQuote'">
			<ol class="breadcrumb padding-left-0">
				<li><a>UPDATE A PAYER</a></li>
			</ol>
		</div>
		<div class="">
			<table class="table table-striped b-t b-light">
				<tr>
					<th colspan=1 class="width_1 text-center">     <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]" ng-model="selectall" ng-click="selectAll(selectall)" >
         <i></i>
        </label></th>
					<th colspan=1 class="width_10 text-center">QUOT#</th>
					<th colspan=1 class="width_10 text-center">CUSTOMER</th>
					<th colspan=1 class="width_10 text-center">PAYER</th>
					<th colspan=1 class=" width_10 text-center">SERVICE</th>
					<th colspan=1 class=" width_10 text-center">POL</th>
					<th colspan=1 class="width_10 text-center">POD</th>
					<th colspan=1 class="width_10 text-center">VALID FROM</th>
					<th colspan=1 class="width_10 text-center">VALID TILL</th>
					<th colspan=1 class="width_20 text-center" ng-if="type=='createnewQuote'">VALID FROM</th>
					<th colspan=1 class="width_20 text-center">VALID TILL
					<div class="input-group input-append date"
								id="validtilldate">
								<input type="text" class="form-control input-sm"
									name="validtill" id="validtill"
									ng-model="validtill" placeholder='dd/mm/yyyy' /> <span
									class="input-group-addon add-on"> <span
									class="glyphicon glyphicon-calendar"></span>
								</span>
							</div></th>
					<th colspan=1 class="width_10 text-center">Remarks
						<div class="input-group " ng-if="companydetails.text!='C0001'">
									<input type="text" ng-model="hdrremarks"    id="hdrremarks"  
										class="form-control"  ng-blur="changedtheremarks(hdrremarks)">
							</div>
					
					</th>
					<th colspan=1 class="width_10 text-center" ng-if="userId=='E276' || userId=='M001'">Action
					
					</th>
				</tr>
				<tbody ng-repeat="(trIndex, row) in rowCollection"
					>
					<tr>
						<td><label class="i-checks m-b-none"> <input
								type="checkbox" ng-model="row.select" id="section{{trIndex}}" ng-click="selectone(row.select)" ng-disabled="!row.jv">
								<i></i>
						</label></td> 
						  <!-- ng-if="jv=='true'" -->
						<td class=" width_10">
							<div class="row">
								<div class="col-xs-12">{{row.quotationNo}}</div>
							</div>
						</td>
						<td>{{row.mloName}}</td>
						<td  ng-if="type !='updateQuote'">{{row.payername}}</td>
						<td  ng-if="type=='updateQuote'" ><selectivity list="row.payerList" property="row.payerCode"
										id="payer_id" ng-model="row.payerCode"></selectivity></td>
						
						<td>{{row.sectorName}}</td>
						<td>{{row.pol}}</td>
						<td>{{row.pod}}</td>
						<td>{{row.validFrom}}</td>
						<td>{{row.validTill}}</td>

						<td  ng-if="type=='createnewQuote'" >
							<div class="input-group input-append date"
								id="subValidfromDate{{trIndex}}">
								<input type="text" class="form-control input-sm"
									name="subValidfrom" id="subValidfrom{{trIndex}}"
									ng-model="row.startDate" placeholder='dd/mm/yyyy' /> <span
									class="input-group-addon add-on"> <span
									class="glyphicon glyphicon-calendar"></span>
								</span>
							</div>
						</td>
						<td>
							<div class="input-group input-append date"
								id="subValidToDate{{trIndex}}">
								<input type="text" class="form-control input-sm"
									name="subValidTo" id="subValidTo{{trIndex}}"
									ng-model="row.endDate" placeholder='dd/mm/yyyy' /> <span
									class="input-group-addon add-on"> <span
									class="glyphicon glyphicon-calendar"></span>
								</span>
							</div>
						</td>

						<td ng-if="type=='extendquote'">	<textarea ng-model="row.remarks" style="width: 135px;"  id="remarks" rows="2"
										class="form-control"  ></textarea> </td>
										
										<td ng-if="type!='extendquote'">{{row.remarks}} </td>
						<td ng-if="userId=='E276' || userId=='M001'" ><span data-toggle="tooltip" title="Invalid">  
          						<i class="fa fa-exclamation-circle text-danger-dker text" data-ng-click="deleteRow(row.quotationNo,row.qpp_id,trIndex)" title="Invalid"></i>
         							</span></td>

					</tr>

				</tbody>
			</table>
			
			<div class="col-sm-12">
						<fieldset>

							<div class="form-group" ng-if ="type=='extendquote'">
								<label class="col-md-2 control-label" style="margin-right:-10%">Comments</label>
								<div class="col-md-6">
									<textarea data-ng-model="quotation.comments"
									id="comments" name="comments"
									class="custom-scroll width_100 textareath" rows="2"   
									>
	            </textarea>
								</div>
							</div>
							</fieldset>
							</div>
			
			<br>
			<br>
			<div class="text-center">
				<button ng-click="saveNewQuot(table)" class="btn btn-sm btn-info"
					type="button" >
					<i class="fa fa-plus">Save</i>
				</button>
				
				
			</div>
		</div>
	</div>
</div>

 <script type="text/ng-template" id="quotationinvaild">

<div class="modal-header">CONFIRMATION</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
Do you want to  Invaild the  Quotation?
  </div>
 </div> 
</div>
<div class="modal-footer">

 <button class="btn btn-info" type="button" ng-click="deleteconfirm()">YES</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>
</div>
 </script>
