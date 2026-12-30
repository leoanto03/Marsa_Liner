<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
table.dataTable thead .sorting:after {
  content: "";
}

.input-group-addon{
display:none !important;
}
.form-control
{
 background-color:white !important;
 border:0px !important;
}
.b-grey{
border:0px !important;
}
.form-label-control{
line-height: 35px;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form"  data-st-table="displayedCollection"  data-st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  
   <div class="widget-body ">
   <input type="hidden" value="${form_code}" id="form_code_id">
    <div class="form-horizontal">
       <div class="col-sm-12 col-md-12 col-lg-12">
         <div class="col-sm-4 col-md-4 col-lg-4">
          <fieldset>
                     
           <div class="form-group ">
            <label class="col-md-5 control-label bold">Vessel :  </label>
            <div class="col-md-7">
            <label class="form-label-control"> {{reportHeader.vessel}}</label>
            </div>
           </div>
           
           <div class="form-group ">
             
            <label class="col-md-5 control-label bold">POL :  </label>
            <div class="col-md-7">
            <label class="form-label-control"> {{reportHeader.pol}}</label>
            </div>
            </div>
           
          
           
           <!-- <div class="form-group ">
            <label class="col-md-5 control-label bold">Customer :  </label>
            <div class="col-md-7">
            <label class="form-label-control"> {{reportHeader.customer}}</label>
            </div>
           </div> -->
           
           
          </fieldset>
         </div>
         <div class="col-sm-4 col-md-4 col-lg-4">
          <fieldset>
           <div class="form-group ">
            <label class="col-md-5 control-label bold">Voyage :  </label>
            <div class="col-md-7">
            <label class="form-label-control"> {{reportHeader.voyage}}</label>
            </div>
           </div>
            <div class="form-group ">
            <label class="col-md-5 control-label bold">POD :  </label>
            <div class="col-md-7">
            <label class="form-label-control"> {{reportHeader.pod}}</label>
            </div>
           </div>
           
        </fieldset>
         </div>
         <div class="col-sm-4 col-md-4 col-lg-4">
          <fieldset>
          
          <div class="form-group ">
            <label class="col-md-5 control-label bold">&nbsp;</label>
            <div class="col-md-7">
            <label class="form-label-control">&nbsp; </label>
            </div>
           </div>
            <div class="form-group ">
            <label class="col-md-5 control-label bold">FPOD :  </label>
            <div class="col-md-7">
            <label class="form-label-control"> {{reportHeader.fpod}}</label>
            </div>
           </div>
           
           
        </fieldset>
         </div>
        </div>
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       
        <button class="btn btn-success ng-scope" ng-click="updateCustomerSlotMap(displayedCollection)">
       Update Customer
       </button>
       <button class="btn btn-danger" ng-click="cancel()">
             Cancel
        </button>
      </div>
     
     </div>
    </div>
    <div class="dynamic-table m-t-sm" >
    
  
    <div class="table-responsive col-sm-12 col-md-12 col-lg-12 m-t-sm" >
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
     <thead class="dataTables-Main-Head">
     <thead>
     <tr>
      <!--  <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></th> -->
        <th class="sorting width_5 padding-both-side-5" >Sl.No.</th>    
       <th class="sorting width_10 padding-both-side-5" >SLotMsg DTL ID</th>
       <th class="sorting width_7 padding-both-side-5" >Customer ISO Code</th>
       <th class="sorting width_20 padding-both-side-5" >Customer</th>
       <th class="sorting width_7 padding-both-side-5" >Container No.</th>       
       <th class="sorting width_4 padding-both-side-5" >POL</th>
       <th class="sorting width_5 padding-both-side-5" >POD</th>
       <th class="sorting width_5 padding-both-side-5" >Slot</th>
       <th class="sorting width_5 padding-both-side-5" >Weight</th>
       
       
       
      </tr>
      </thead>
    <tbody class="dataTables-Main-Body" >
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"     ng-repeat=" slotMessageObj in displayedCollection"  >
       <!-- <td><label class="i-checks m-b-none">
        <input type="checkbox"  id="select"><i></i></label></td> -->
      
       <td class="width_5 padding-both-side-5" >{{slotMessageObj.serialNo}}</td>
       <td class="width_8 padding-both-side-2" >{{slotMessageObj.slotMessageDetailId}}</td>
       <td class="width_4 padding-both-side-2" >{{slotMessageObj.mloIsoCode}}</td>
        <td class="width_17 inputGroupContainer">
           <selectivity list="customerList"
          property="slotMessageObj.mloCode" id="mloCode" name="mloCode"></selectivity>
          <!-- <selectivity list="customerList" property="reportHeader.customer" id="customer"></selectivity> -->
        </td>    
       <td class="width_7 padding-both-side-2" >{{slotMessageObj.containerNumber}}</td>
       <td class="width_5 padding-both-side-2" >{{slotMessageObj.pol}}</td>
       <td class="width_5 padding-both-side-2">{{slotMessageObj.pod}}</td>       
       <td class="width_5 padding-both-side-2" >{{slotMessageObj.slot}}</td>
       <td class="width_5 padding-both-side-2">{{slotMessageObj.weight}}</td>
      </tr>
     </tbody>
    </table>
   
    <footer class="panel-footer">
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
    </footer>
    </div> 
     </div>
     
    </div> 

 </div>
</div>

