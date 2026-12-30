<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<security:authentication var="user" property="principal" />
<style>
.level_class2{
	background:#6ca5ee ;
	color: #fff;
	font-size:15px;
	font-weight:bold;
}
.level_class1,.level_class1:hover{
background: #e58b90 ;
	color: #fff;
	font-size:15px;
	font-weight:bold;	
}
.level_class3{
background: #79c07c ;
	color: #fff;
	font-size:15px;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
 			<div class="panel panel-default panel-default-form">
  				<%@include file="/views/layout/panel-header-form.jsp"%>
  				<input type="hidden" value="${form_code}" id="form_code_id">
  				<div class="panel-body">
    			<div class="row">
					     	<div class="col-sm-12 col-md-3 col-lg-3">
								<fieldset>
								<input type="hidden" id="companyCode" value="${user.companyCode}">
									<div class="form-group">
										<label class="col-md-5 control-label"> Company
										</label>
										<div class="col-md-7">
											
											 <select id="txtCompanyCode" multiple="multiple" name="multiselect[]" ng-model="companyCodes"
											 ng-options="option.id as option.text for option in companyList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div>
								</fieldset>
							</div>
							
							<div class="col-sm-12 col-md-3 col-lg-3">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> User
										</label>
										<div class="col-md-7">
											
											 <select id="txtUserCode" multiple="multiple" name="multiselect[]" ng-model="userCodes"
											 ng-options="option.id as option.text for option in lUserList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in lUserList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div>
								</fieldset>
							</div>
							
							<div class="col-sm-12 col-md-3 col-lg-3">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Voucher Type
										</label>
										<div class="col-md-7">
											
											 <select id="txtVoucherCode" multiple="multiple" name="multiselect[]" ng-model="vouchertypes"
											 ng-options="option.id as option.text for option in lvoucherTypeList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in lvoucherTypeList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div>
								</fieldset>
							</div>
							
							<div class="col-sm-12 col-md-3 col-lg-3">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Department
										</label>
										<div class="col-md-7">
											
											 <select id="txtDeptCode" multiple="multiple" name="multiselect[]" ng-model="departmentCodes"
											 ng-options="option.id as option.text for option in ldepartmentList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in ldepartmentList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div>
								</fieldset>
							</div>
							 
						</div>
						<br>
						<div class="row">
							<div class="col-md-12">
							
								<div class="col-sm-12 col-md-3 col-lg-3">
								<fieldset>
									<div class="form-group">
             							<label for="inputPassword" class="control-label col-md-5">From Date
             							<span style="color: red;">*</span></label>
            								<div class="col-md-7">
             									<div class="input-group input-append date" id="tb_fromDate">
                									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
                									ng-model="userEntry.fromDate" name="fromDate" id="fromDate">
		           									 <span class="input-group-addon add-on">
                        								<span class="glyphicon glyphicon-calendar"></span>
                    								 </span>
        									     </div>
            								</div>
           							</div>
								</fieldset>
							</div>
							
							<div class="col-sm-12 col-md-3 col-lg-3">
								<fieldset>
									<div class="form-group">
             							<label for="inputPassword" class="control-label col-md-5">To Date
             							<span style="color: red;">*</span></label>
            								<div class="col-md-7">
             									<div class="input-group input-append date" id="tb_toDate">
                									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
                									ng-model="userEntry.toDate" name="toDate" id="toDate">
		           									 <span class="input-group-addon add-on">
                        								<span class="glyphicon glyphicon-calendar"></span>
                    								 </span>
        									     </div>
            								</div>
           							</div>
           					</fieldset>
						</div>
							</div>
						</div>

						<!-- Form Action -->
						<div class="form-actions">
					         <div class="row">
						          <div class="col-md-12 ">
						          <security:authorize access="hasRole('${form_code}_${view}')">
           							<button class="btn btn-success" ng-click="submit()">
            								<i class="fa fa-search"> </i>View Report
           							</button>
           							</security:authorize>
           							<a id="TBExport" style="display:none"
						href="filePath/UserEntry.xls"
						download="UserEntry.xls"></a>
           							<button class="btn btn-primary" ng-click="exportExcel()">
            								<i class="fa fa-download"> </i>Export Excel
           							</button>
						           <button class="btn btn-info" type="reset" class="btn btn-success" ng-click="formreset()">
						            <i class="fa fa-undo"> </i>Reset
						           </button>
         						 </div>
        						 </div>
       					</div>
       					
         				<br>
         				<div class="table-responsive"  ng-show="rowCollection.length > 0">
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info"  >
     <thead class="dataTables-Main-Head">
      <tr role="row">
       <th class="width_1"></th>
       <th class="sorting width_10"  >User</th>
       <th class="sorting width_10"  >Voucher Type</th>
       <th class="sorting width_10" >Count</th> 
      </tr>
     </thead>
     <c:set var="vouchercounttot" value="0"   />

     <tbody class="dataTables-Main-Body"   >
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objuserEntry in rowCollection"  >
       <td class="width_1"  ></td>
      
       <td class="width_10" ng-if="objuserEntry.vouchertype != 'Total'">
        {{objuserEntry.createdby}}
       </td>
       <td class="width_10"  ng-if="objuserEntry.vouchertype != 'Total'">
        {{objuserEntry.vouchertype}}
       </td>
       <td class="width_10"  ng-init="rowCollection.total.vouchercount = rowCollection.total.vouchercount + objuserEntry.vouchercount"  ng-if="objuserEntry.vouchertype != 'Total'">
        {{objuserEntry.vouchercount}}
       </td>
       
       <td class="width_10" ng-if="objuserEntry.vouchertype == 'Total'">
        <b>{{objuserEntry.createdby}}</b>
       </td>
       <td class="width_10"  ng-if="objuserEntry.vouchertype == 'Total'">
         <b>{{objuserEntry.vouchertype}}</b>
       </td>
       <td class="width_10"     ng-if="objuserEntry.vouchertype == 'Total'">
        <b> {{objuserEntry.vouchercount}}</b>
       </td>
      </tr>
      <tr>  
       <td class="width_1"></td>
      <td  class="width_10"><b>Total</b></td>
      <td  class="width_10"></td>
      <td class="width_10"><b>{{rowCollection.total.vouchercount}}</b></td>
      </tr>
     </tbody>
    </table>
   </div> 
   
   <Br><br>
<div class="table-responsive" ng-show="rowCollection1.length > 0">
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
     <thead class="dataTables-Main-Head">
      <tr role="row">
       <th class="width_1"></th>
       <th class="sorting width_10"  >Name</th>
       <th class="sorting width_5"  >JV</th>
       <th class="sorting width_5" >PIN</th> 
       <th class="sorting width_5" >DPI</th> 
       <th class="sorting width_5"  >PIA</th>
       <th class="sorting width_5"  >DPA</th>
       <th class="sorting width_5" >PCN</th> 
       <th class="sorting width_5"  >PHC</th>
       <th class="sorting width_5" >SI</th> 
       <th class="sorting width_5"  >GI</th>
       <th class="sorting width_5" >CN</th> 
       <th class="sorting width_5"  >DN</th>
       <th class="sorting width_5" >BR</th> 
       <th class="sorting width_5"  >AR</th>
       <th class="sorting width_5" >BP</th> 
       <th class="sorting width_5"  >SET</th>
       <th class="sorting width_5" >CON</th> 
       <th class="sorting width_5"  >ABR</th>
       <th class="sorting width_5" >ABP</th> 
        <th class="sorting width_5" >Total</th> 
      </tr>
     </thead>
     
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objuserEntry in rowCollection1">
       <td class="width_1"  ></td>
      
       <td class="width_5">
        <span tooltip="{{objuserEntry.createdby}}" class="tool-tip-span text-wrap" ng-bind="objuserEntry.createdby"></span>
       </td>
       <td class="width_5" ng-init="rowCollection1.total.jv1 = rowCollection1.total.jv1 + objuserEntry.jv1">
        <span tooltip="{{objuserEntry.jv1}}" class="tool-tip-span text-wrap" ng-bind="objuserEntry.jv1"></span>
       </td>
       <td class="width_5"  ng-init="rowCollection1.total.pin = rowCollection1.total.pin + objuserEntry.pin">
        <span tooltip="{{objuserEntry.pin}}" class="tool-tip-span text-wrap" ng-bind="objuserEntry.pin"></span>
       </td>
       <td class="width_5"  ng-init="rowCollection1.total.dpi = rowCollection1.total.dpi + objuserEntry.dpi">
        <span tooltip="{{objuserEntry.dpi}}" class="tool-tip-span text-wrap" ng-bind="objuserEntry.dpi"></span>
       </td>
       <td class="width_5"  ng-init="rowCollection1.total.pia = rowCollection1.total.pia + objuserEntry.pia">
        <span tooltip="{{objuserEntry.pia}}" class="tool-tip-span text-wrap" ng-bind="objuserEntry.pia"></span>
       </td>
       <td class="width_5"  ng-init="rowCollection1.total.dpa = rowCollection1.total.dpa + objuserEntry.dpa">
        <span tooltip="{{objuserEntry.dpa}}" class="tool-tip-span text-wrap" ng-bind="objuserEntry.dpa"></span>
       </td>
       <td class="width_5"  ng-init="rowCollection1.total.pcn = rowCollection1.total.pcn + objuserEntry.pcn">
        <span tooltip="{{objuserEntry.pcn}}" class="tool-tip-span text-wrap" ng-bind="objuserEntry.pcn"></span>
       </td>
       <td class="width_5"  ng-init="rowCollection1.total.phc = rowCollection1.total.phc + objuserEntry.phc">
        <span tooltip="{{objuserEntry.phc}}" class="tool-tip-span text-wrap" ng-bind="objuserEntry.phc"></span>
       </td>
       <td class="width_5"  ng-init="rowCollection1.total.si = rowCollection1.total.si + objuserEntry.si">
        <span tooltip="{{objuserEntry.si}}" class="tool-tip-span text-wrap" ng-bind="objuserEntry.si"></span>
       </td>
         <td class="width_5"  ng-init="rowCollection1.total.gi = rowCollection1.total.gi + objuserEntry.gi">
        <span tooltip="{{objuserEntry.gi}}" class="tool-tip-span text-wrap" ng-bind="objuserEntry.gi"></span>
       </td>
       <td class="width_5"  ng-init="rowCollection1.total.cn = rowCollection1.total.cn + objuserEntry.cn">
        <span tooltip="{{objuserEntry.cn}}" class="tool-tip-span text-wrap" ng-bind="objuserEntry.cn"></span>
       </td>
       <td class="width_5"  ng-init="rowCollection1.total.dn = rowCollection1.total.dn + objuserEntry.dn">
        <span tooltip="{{objuserEntry.dn}}" class="tool-tip-span text-wrap" ng-bind="objuserEntry.dn"></span>
       </td>
       <td class="width_5"  ng-init="rowCollection1.total.br = rowCollection1.total.brv + objuserEntry.br">
        <span tooltip="{{objuserEntry.br}}" class="tool-tip-span text-wrap" ng-bind="objuserEntry.br"></span>
       </td>
       <td class="width_5"  ng-init="rowCollection1.total.ar = rowCollection1.total.ar + objuserEntry.ar">
        <span tooltip="{{objuserEntry.ar}}" class="tool-tip-span text-wrap" ng-bind="objuserEntry.ar"></span>
       </td>
       <td class="width_5"  ng-init="rowCollection1.total.bp = rowCollection1.total.bp + objuserEntry.bp">
        <span tooltip="{{objuserEntry.bp}}" class="tool-tip-span text-wrap" ng-bind="objuserEntry.bp"></span>
       </td>
       <td class="width_5"  ng-init="rowCollection1.total.sett = rowCollection1.total.sett + objuserEntry.sett">
        <span tooltip="{{objuserEntry.sett}}" class="tool-tip-span text-wrap" ng-bind="objuserEntry.sett"></span>
       </td>
       <td class="width_5"  ng-init="rowCollection1.total.con = rowCollection1.total.con + objuserEntry.con">
        <span tooltip="{{objuserEntry.con}}" class="tool-tip-span text-wrap" ng-bind="objuserEntry.con"></span>
       </td>
       <td class="width_5"  ng-init="rowCollection1.total.abr = rowCollection1.total.abr + objuserEntry.abr">
        <span tooltip="{{objuserEntry.abr}}" class="tool-tip-span text-wrap" ng-bind="objuserEntry.abr"></span>
       </td>
       <td class="width_5"  ng-init="rowCollection1.total.abp = rowCollection1.total.abp + objuserEntry.abp">
        <span tooltip="{{objuserEntry.abp}}" class="tool-tip-span text-wrap" ng-bind="objuserEntry.abp"></span>
       </td>
       <td class="width_5" ng-init="rowCollection1.total.total = rowCollection1.total.total + objuserEntry.total">
        <span tooltip="{{objuserEntry.total}}" class="tool-tip-span text-wrap" ng-bind="objuserEntry.total"></span>
       </td>
      </tr>
      <tr>
       <td class="width_1"></td>
      <td  class="width_5"><b>Total</b></td>
      <td class="width_5"><b>{{rowCollection1.total.jv1}}</b></td>
       <td class="width_5"><b>{{rowCollection1.total.pin}}</b></td>
        <td class="width_5"><b>{{rowCollection1.total.dpi}}</b></td>
       <td class="width_5"><b>{{rowCollection1.total.pia}}</b></td>
        <td class="width_5"><b>{{rowCollection1.total.dpa}}</b></td>
       <td class="width_5"><b>{{rowCollection1.total.pcn}}</b></td>
       <td class="width_5"><b>{{rowCollection1.total.phc}}</b></td>
       <td class="width_5"><b>{{rowCollection1.total.si}}</b></td>
       <td class="width_5"><b>{{rowCollection1.total.gi}}</b></td>
       <td class="width_5"><b>{{rowCollection1.total.cn}}</b></td>
       <td class="width_5"><b>{{rowCollection1.total.dn}}</b></td>
       <td class="width_5"><b>{{rowCollection1.total.br}}</b></td>
       <td class="width_5"><b>{{rowCollection1.total.ar}}</b></td>
       <td class="width_5"><b>{{rowCollection1.total.bp}}</b></td>
       <td class="width_5"><b>{{rowCollection1.total.sett}}</b></td>
       <td class="width_5"><b>{{rowCollection1.total.con}}</b></td>
       <td class="width_5"><b>{{rowCollection1.total.abr}}</b></td>
       <td class="width_5"><b>{{rowCollection1.total.abp}}</b></td>
       <td class="width_5"><b>{{rowCollection1.total.total}}</b></td>
    </tr>
     </tbody>
    </table>
   </div> 
  </div>
		</div>		
			     	

				</div> <!-- /panel-body -->
			</div> <!-- /panel-default -->
		</div>
	
