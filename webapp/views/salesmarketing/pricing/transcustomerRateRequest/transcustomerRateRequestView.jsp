<style>
.borderclass{
    border: 2px solid !important;
    border-color: #aaa !important;
}
</style>
<input type="hidden" ng-model="form_code" value="F3498">
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <div class="table-responsive ">
    <table class="table table-bordered" width="100%" role="grid">
     <thead class="dataTables-Main-Head">
      <tr class="active">
       <th colspan=1 class="text-center borderclass">Quotation No</th>
       <th colspan=1 class="text-center borderclass">Issue Date</th>
       <th colspan=1 class="text-center borderclass">Customer</th>
       <th colspan=1 class="text-center borderclass">Payer</th>
       <th colspan=1 class="text-center borderclass">Quotation Type</th>
        <th colspan=1 class="text-center borderclass">Remarks</th>
        <th colspan=1 class="text-center borderclass">Vessel</th>
        <th colspan=1 class="text-center borderclass">Voyage</th>
         <th colspan=1 class="text-center borderclass">TEUS</th>
         <th colspan=1 class="text-center borderclass">Sub Slot</th>
      </tr>
     </thead>
     <tr ng-repeat-start="objTranslationItem in lTransQuotobj">
      <td colspan=1 class="borderclass" >
       <span class="tool-tip-span">{{objTranslationItem.quotationNo}}</span>
      </td>
      <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTranslationItem.dataOfIssue}}</span>
      </td>
      <td colspan=1 class="borderclass">
       <span colspan=1>{{objTranslationItem.mloCode}},{{objTranslationItem.mloAddress}}</span>
      </td>
      <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTranslationItem.payerCode}},{{objTranslationItem.payerAddress}}</span>
      </td>
      <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTranslationItem.quotationType}}</span>
      </td>
        <td colspan=1 class="borderclass" ng-if="!isCustomer || companyCode!='C0001'">
       <span class="tool-tip-span">{{objTranslationItem.remarks}}</span>
      </td>
      
        <td colspan=1 class="borderclass" ng-if="isCustomer && companyCode=='C0001'">
     <input type="text" ng-model="objTranslationItem.remarks" class="form-control">
      </td>
      
      
        <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTranslationItem.vessel}}</span>
      </td>
        <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTranslationItem.voyage}}</span>
      </td>
        <td colspan=1 class="borderclass">
       {{objTranslationItem.teus}}
      </td>
       <td colspan=1 class="borderclass">
       {{objTranslationItem.slotname}}
      </td>
      
      
     </tr>
             <tr class="active ">
       <th colspan=1 class="borderclass">Created By</th>
       <th colspan=1  class="borderclass">Created Date</th>
       <th colspan=1 class="borderclass">Modified By</th>
       <th colspan=1 class="borderclass">Customer Approved Date</th> 
       <th colspan=2 class="borderclass">Modified Date</th>
     
         <th colspan=1 class="borderclass">PHC Payer</th> 
          <th colspan=2 class="borderclass">Container Type</th> 
          <th colspan=1 class="borderclass">Container Type Billing</th> 
      </tr>
      
        <tr class=" " >
       <td colspan=1 class="borderclass">{{objTranslationItem.createdby}}</td>
       <td colspan=1  class="borderclass">{{objTranslationItem.createddt}}</td>
       <td colspan=1 class="borderclass">{{objTranslationItem.modifiedby}}</td>
       <td colspan=1 class="borderclass">{{objTranslationItem.customerapprovedate}}</td> 
       <td colspan=2 class="borderclass">{{objTranslationItem.modifieddt}}</td>
       
        <td colspan=1 class="borderclass">
      {{objTranslationItem.phcPayerName}}
    </td> 
     <td colspan=2 class="borderclass">
      {{objTranslationItem.containerType}}
    </td> 
     
    <td colspan=1 class="borderclass">
      {{objTranslationItem.containerTypeBilling}}
    </td> 
      </tr>
       <tr ng-if="isCustomer"><td colspan=10 class="borderclass">
      
      <div class="row book-widget-row" >
					<div class="col-sm-12 col-md-6 col-lg-6">
					
					<div class="form-group" >							
							<label class="col-md-3 control-label">File Upload </label>
								<div class="col-md-7">
								<div class="input-group">
								 <input type="file" class="form-control btn-primary" name="excelfile"
								  onchange="angular.element(this).scope().uploadFile(this)" />
								  
								  	<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="adduploadfiles()" data-toggle="tooltip" title="Add File">
											<i class="fa fa-plus"></i>
										</button>
									</span>
									</div>
								</div>
							</div>
					</div>
					<div class="col-sm-12 col-md-6 col-lg-6">
						<div class="" ng-repeat="(tIndex, filelist) in quotation.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											<div ng-if="filelist.quotation!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											</div>
											
											<div ng-if="filelist.quotation==''">
											{{tIndex+1}} ) <a style="color:green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
											</div>
							
							</div>
							<div class="" ng-repeat="(tIndex, filelist) in objTranslationItem.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											<div ng-if="filelist.quotation!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											</div>
											
											<div ng-if="filelist.quotation==''">
											{{tIndex+1}} ) <a style="color:green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
											</div>
							
							</div>
					</div>
					</div>
      </td> 
      
      </tr>
       <tr ng-if="!isCustomer">
      <td colspan=2 class="borderclass"><b>	Attached Files</b></td>
      	<td colspan=8 class="borderclass"><span class="tool-tip-span" ng-repeat="(tIndex, filelist) in objTranslationItem.files">
					 
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>

											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											<br>
							
						 
						</span></td>
      </tr>
     <tr ng-repeat-start="objTranstableItem in objTranslationItem.charges">
      <td colspan=7></td>
     </tr>
     <tr class="active" ng-repeat-start="objTransrowItem in objTranstableItem.chargesDetails">
      <th colspan=1 class="text-center borderclass">Terms Of Shipment</th>
      <th colspan=1 class="text-center borderclass">POL</th>
      <th colspan="3" class="text-center borderclass">POT</th>
      <th colspan=1 class="text-center borderclass">FPOD</th>
      <th colspan=1 class="text-center borderclass">VALID FROM</th>
      <th colspan=1 class="text-center borderclass">VALID TILL</th>
      <th colspan=2 class="text-center borderclass"></th>
     </tr>
     <tr>
      <td colspan=1 class="borderclass">{{objTransrowItem.termsofshipment}}</td>
      <td colspan=1 class="borderclass">{{objTransrowItem.pol}}</td>
   
      <td colspan=3 class="borderclass">
       <span ng-repeat="(portIndex, pot) in objTransrowItem.potList" class="tool-tip-span"><b>POT {{portIndex+1}} - </b>
       
        {{pot.pot}}       <br>
        
       
      </span>
      </td>
         <td colspan=1 class="borderclass">{{objTransrowItem.pod}}</td>
      <td colspan=1 class="text-center borderclass">
       <span class="tool-tip-span">{{objTransrowItem.validFrom}}</span>
      </td>
      <td colspan=1 class="text-center borderclass" >
       <span class="tool-tip-span">{{objTransrowItem.validTill}}</span>
      </td>
        <td colspan=1 class="borderclass" ng-if="isCustomer &&  objTransrowItem.reqStatus.toUpperCase()=='WAITING'">
         <span data-toggle="tooltip" title="Approve" class="text-right" style="margin-left: 10px;">
         <i class="fa fa-check fa-2x text-success" data-ng-click="custPortPairResponse(objTransrowItem,'A')" ></i>
        </span>
          <span data-toggle="tooltip" title="Reject" class="text-right" style="margin-left: 10px;">
         <i class="fa fa-close  fa-2x text-danger" data-ng-click="custPortPairResponse(objTransrowItem,'R')" ></i>
        </span>
        
        
      </td>
      <td colspan=2 class="borderclass" ng-if="isCustomer &&  objTransrowItem.reqStatus.toUpperCase()!='WAITING'">
       {{objTransrowItem.reqStatus}}
       </td>
        <td colspan=2 class="borderclass" ng-if="!isCustomer">
       {{objTransrowItem.reqStatus}}
       </td>
     </tr>
      <tr class="active"  ng-if="companyCode=='C0001'"><td colspan=3><b>PRICING REFERENCE</b></td><td colspan=8> {{objTransrowItem.pricingremarks}} </td> </tr>
     <tr class="active" ng-repeat-start="(handsonindex,objTranshandsonItem) in objTransrowItem.handson">
     <th ng-show="handsonindex!=0" colspan=4 class="success borderclass">TYPE OF CHARGES  ({{objTransrowItem.heading[handsonindex]}})</th>
      <th ng-show="handsonindex!=0" class="success borderclass">M20</th>
      <th ng-show="handsonindex!=0" class="success borderclass">M40</th>
      <th ng-show="handsonindex!=0" class="success borderclass">M45</th>
      <th ng-show="handsonindex!=0" class="success borderclass">D20</th>
      <th ng-show="handsonindex!=0" class="success borderclass">D40</th>
      <th ng-show="handsonindex!=0" class="success borderclass">D45</th>
      
       <th ng-show="handsonindex==0" colspan=4 class="danger borderclass">TYPE OF CHARGES  ({{objTransrowItem.heading[handsonindex]}})</th>
      <th ng-show="handsonindex==0" class="danger borderclass">M20</th>
      <th ng-show="handsonindex==0" class="danger borderclass">M40</th>
      <th ng-show="handsonindex==0" class="danger borderclass">M45</th>
      <th ng-show="handsonindex==0" class="danger borderclass">D20</th>
      <th ng-show="handsonindex==0" class="danger borderclass">D40</th>
      <th ng-show="handsonindex==0" class="danger borderclass">D45</th>
     </tr>
      
     <tr ng-repeat="objTranshandsonItem in objTranshandsonItem"
      ng-show="objTranshandsonItem.M20!=0.0 || objTranshandsonItem.M40!=0.0 || objTranshandsonItem.M45!=0.0 ||
            objTranshandsonItem.D20!=0.0 || objTranshandsonItem.D40!=0.0 || objTranshandsonItem.D45!=0.0 ">
      <td class="width_20 borderclass" colspan=4>
       <span class="tool-tip-span">{{objTranshandsonItem.Type}}</span>
      </td>
      <td class="width_6 borderclass">
       <span class="tool-tip-span">{{objTranshandsonItem.M20}}</span>
      </td>
      <td class="width_6 borderclass">
       <span class="tool-tip-span">{{objTranshandsonItem.M40}}</span>
      </td>
      <td class="width_6 borderclass">
       <span class="tool-tip-span">{{objTranshandsonItem.M45}}</span>
      </td>
      <td class="width_6 borderclass">
       <span class="tool-tip-span">{{ objTranshandsonItem.D20}}</span>
      </td>
      <td class="width_6 borderclass">
       <span class="tool-tip-span">{{objTranshandsonItem.D40}}</span>
      </td>
      <td class="width_6 borderclass">
       <span class="tool-tip-span">{{objTranshandsonItem.D45}}</span>
      </td>
     </tr>
       <tr ng-repeat-end></tr>
     <tr ng-repeat-end></tr>
     <tr ng-repeat-end></tr>
     <tr ng-repeat-end></tr>
    </table>
   </div>
  </div>
  <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <div class="content">
       <div class="form-actions">
        <div class="row">
         <div class="col-md-12">
          <button class="btn btn-success" type="button" ng-if="isCustomer" ng-click="custResponse('A')">
           <i class="fa fa-check"></i>
           Accept
          </button>
          <button class="btn btn-warning" type="button" ng-if="isCustomer" ng-click="custResponse('R')">
           <i class="fa fa-close"></i>
           Reject
          </button>
          <button class="btn btn-danger" type="button"   ng-click="cancel()">
           <i class="fa fa-arrow-left"></i>
           Back
          </button>
              <security:authorize access="hasRole('F3498_${modify}')">
			<button class="btn btn-info" ng-click="saveAs()" type="button" ng-if="!isCustomer" >Save
				As</button>
				</security:authorize>
         </div>
        </div>
       </div>
      </div>
     </div>
    </div>

 </div>
</div>
