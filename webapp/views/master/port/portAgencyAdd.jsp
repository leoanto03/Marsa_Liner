<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a>Master</a>
    </li>
    <li>
     <a x-ui-sref="app.master.port">Port</a>
    </li>
    <li>
     <a x-ui-sref="app.master.port.portMaster">PortAgency</a>
    </li>
    <li>
     <a x-ui-sref="app.master.port.master-add">Add</a>
    </li>
   </ol>
  </div>
  <div class="panel-body">
       <form class="form-horizontal" name="portAgencyForm" role="form" novalidate method="post">
        <div class="row">
         <div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
          <fieldset>
           <div class="form-group">   
             <label class="col-md-4 control-label">Vessel Name<span style="color: red;">*</span></label> 
               <div class="col-md-5 ">
             <selectivity  list="vesselList" property="portAgencyData.vesselCode" ng-model="portAgencyData.vesselCode" name="vesselCode" form-name="portAgencyForm" validation="required"  friendly-name="Vessel Name" ></selectivity>
                </div>

           </div>
           <div class="form-group">
            <label class="col-md-4 control-label">Port Code<span style="color: red;">*</span></label>
            <div class="col-md-5 ">
             <selectivity  list="portList" property="portAgencyData.portName"  ng-model="portAgencyData.portName" name="portName" form-name="portAgencyForm" validation="required"  friendly-name="Port Code" id="portId"></selectivity>
              </div> 
           </div>
           <div class="form-group">
            <label class="col-md-4 control-label">Port Dues<span style="color: red;">*</span></label>
            <div class="col-md-5 inputGroupContainer">
             <input type="text" class="text-right form-control input-sm" name="portDues" 
             ng-model="portAgencyData.portDues" placeholder="0.00" validation="required"  friendly-name="Port Dues"
              >
            </div>
           </div>
              <div class="form-group">
            <label class="col-md-4 control-label">Agency Charges<span style="color: red;">*</span></label>
            <div class="col-md-5 inputGroupContainer">       
            <input type="text"  name="agencyCharges" class="text-right form-control input-sm"
              ng-model="portAgencyData.agencyCharges" placeholder="0.00" validation="required"  friendly-name="Agency Charges">
            </div>
           </div>          
 
          </fieldset>	
         </div>
        </div>
        <div class="form-actions text-center">
         <div class="row">
          <div class="col-md-12 ">
           
            <button class="btn btn-success" class="btn btn-success"  ng-if ="!portAgencyData.isEdit" ng-click="save(portAgencyForm,portAgencyData)" type="button"><i class="fa fa-save"></i>Save</button>
           
             <button class="btn btn-success" type="button" class="btn btn-success" ng-if ="portAgencyData.isEdit" ng-click="update(portAgencyForm,portAgencyData)" ><i class="fa fa-save"></i>Update</button>
              <button class="btn btn-info" type="button" ng-if ="!portAgencyData.isEdit" class="btn btn-success" ng-click="reset()">
            <i class="fa fa-undo"></i>
            Reset
           </button>
           <button class="btn btn-info" type="button" ng-if ="portAgencyData.isEdit" class="btn btn-success" ng-click="reset1()">
            <i class="fa fa-undo"></i>
            Reset
           </button> 
              <button class="btn btn-danger" type="button" class="btn btn-success" ng-click="cancel()">
        <i class="fa fa-close"></i>
        Cancel
       </button>
          </div>
         </div>
        </div>
       </form>
        </div>
 </div>
</div>
